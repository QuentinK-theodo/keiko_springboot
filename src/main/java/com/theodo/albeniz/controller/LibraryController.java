package com.theodo.albeniz.controller;

import java.util.Collection;

import org.springframework.context.annotation.Import;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.theodo.albeniz.dto.Tune;
import com.theodo.albeniz.services.LibraryServices;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("library")
@RequiredArgsConstructor
@Import(LibraryServices.class)
public class LibraryController {

    private final LibraryServices libraryServices;

    @GetMapping("music")
    public Collection<Tune> getMusic(@RequestParam(required = false) String query) {
        return libraryServices.getAll(query);
    }

    @GetMapping("music/{id}")
    public Tune getMusic(@PathVariable("id") int musicId) {
        return libraryServices.getOne(musicId);
    }

}
