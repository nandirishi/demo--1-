package com.example.demo;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movie")
public class MovieController {
    private final List<Movie> list = new ArrayList<>();

    @GetMapping
    public List<Movie> get() { return list; }

    @PostMapping
    public String add(@RequestBody Movie m) { 
        list.add(m); 
        return "Movie added!"; 
    }
}