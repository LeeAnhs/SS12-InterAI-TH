package com.example.demo.tool;

import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieRequestDto;
import com.example.demo.repository.MovieRepository;
import com.example.demo.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MovieTool {
    private final MovieService  movieService;
    private final MovieRepository movieRepository;
    @McpTool(name = "mcpCreate",description = "create movie")
    public Movie createMovie(MovieRequestDto movieRequestDto) {
        return movieService.createMovie(movieRequestDto);
    }
    @McpTool(
            name = "exportMoviesToMarkdown",
            description = "Export all movies from database to a Markdown file"
    )
    public String exportMoviesToMarkdown(){
        try {
            List<Movie> movies=movieService.findAll();
            Path dir=Path.of("export");
            Files.createDirectories(dir);
            Path file=dir.resolve("movies.md");
            StringBuilder builder=new StringBuilder();
            builder.append("# Movie List\n\n");

            builder.append("## Statistics\n\n");
            builder.append("- Total movies: ")
                    .append(movies.size())
                    .append("\n\n");
            for (Movie movie : movies) {
                builder.append(movie.toString()).append("\n");
            }
            Files.writeString(file, builder.toString());
            return "Exported " + movies.size()
                    + " movies to "
                    + file.toAbsolutePath();
        }catch (IOException e){
            return "exportMoviesToMarkdown failed";
        }

    }
    @McpTool(name = "queryInventory" ,description = "Count the number of movies in the warehouse")
    public Long queryInventory() {
        return movieRepository.count();
    }
}
