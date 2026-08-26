package com.example.demo.mcp.resource;

import com.example.demo.entity.Movie;
import com.example.demo.service.MovieService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MovieResource {
    private final MovieService movieService;
    @McpResource(uri = "/movies", description = "Get all movies" ,name = "mcpMovieResource")
    public String getMovies() throws JsonProcessingException {
        List<Movie> movies = movieService.findAll();
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(movies);
    }
}
