package com.theodo.albeniz.controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.theodo.albeniz.dto.Tune;

@RestController
@RequestMapping("library")
public class LibraryController {

    private final static Map<Integer, Tune> LIBRARY = new HashMap<>();

    static {
        LIBRARY.put(1, new Tune(1, "Thriller", "Michael J."));
        LIBRARY.put(2, new Tune(2, "Uptown Funk", "Bruno M."));
        LIBRARY.put(3, new Tune(3, "The Little Foam Man", "Patrick S."));
    }

    @GetMapping("music")
    public Collection<Tune> getMusic(@RequestParam(required = false) String query) {
        return LIBRARY.values().stream().filter(tune -> 
            query == null
            || tune.getTitle().toLowerCase().contains(query.toLowerCase())
        ).collect(Collectors.toList());
    }

    @GetMapping("music/{id}")
    public Tune getMusic(@PathVariable("id") int musicId) {
        return LIBRARY.get(musicId);
    }

}
