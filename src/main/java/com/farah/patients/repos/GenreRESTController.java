package com.farah.patients.repos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farah.patients.entities.Genre;
import com.farah.patients.repos.GenreRepository;

@RestController
@RequestMapping("/api/genre")
@CrossOrigin("*")
public class GenreRESTController {
	
     @Autowired
	GenreRepository genreRepository;
     @GetMapping
     public List<Genre>getAllGenres()
     {
    	 return genreRepository.findAll();
     }
     @GetMapping("/{id}")
     public Genre getGenreById(@PathVariable("id") Long id ) {
    	 return genreRepository.findById(id).get();
     }
     
}
