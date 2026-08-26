package com.example.demo.service;

import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieRequestDto;
import com.example.demo.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }
    public Movie createMovie(MovieRequestDto movieRequestDto){
        Movie movie = new Movie();
        movie.setTitle(movieRequestDto.getTitle());
        movie.setDescription(movieRequestDto.getDescription());
        return movieRepository.save(movie);
    }
}
