package com.theodo.albeniz.services;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.theodo.albeniz.dto.Tune;

@Service
public class LibraryServices {

    private final static Map<Integer, Tune> LIBRARY = new HashMap<>();

    static {
        LIBRARY.put(1, new Tune(1, "Thriller", "Michael J."));
        LIBRARY.put(2, new Tune(2, "Uptown Funk", "Bruno M."));
        LIBRARY.put(3, new Tune(3, "The Little Foam Man", "Patrick S."));
    }

    public Collection<Tune> getAll(String query) {
        return LIBRARY.values().stream().filter(tune -> 
            query == null
            || tune.getTitle().toLowerCase().contains(query.toLowerCase())
        ).collect(Collectors.toList());
    }

    public Tune getOne(int musicId) {
        return LIBRARY.get(musicId);
    }

}
