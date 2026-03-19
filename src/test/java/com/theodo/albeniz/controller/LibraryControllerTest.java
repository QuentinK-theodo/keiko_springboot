package com.theodo.albeniz.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = LibraryController.class)
@AutoConfigureMockMvc
public class LibraryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetLibraryRoute() throws Exception {
        mockMvc.perform(get("/library/music").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(content().json("[" + 
                "{'id': 1, 'title':'Thriller','author':'Michael J.'}," +
                "{'id': 2, 'title':'Uptown Funk','author':'Bruno M.'}," + 
                "{'id': 3, 'title':'The Little Foam Man','author':'Patrick S.'}" + 
            "]"));
    }

    @Test
    public void testGetOneTuneById() throws Exception {
        mockMvc.perform(get("/library/music/1").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(content().json("{'id': 1, 'title':'Thriller','author':'Michael J.'}"));
    }

    @Test
    public void testGetNonExistentTuneById() throws Exception {
        MvcResult mvcResult = mockMvc.perform(get("/library/music/1000").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andReturn();
        String contentAsString = mvcResult.getResponse().getContentAsString();
        assertEquals("", contentAsString);
    }
    
    @Test
    public void testGetTuneByTitle() throws Exception {
        mockMvc.perform(get("/library/music?query=Thr").contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(content().json("[" + 
                "{'id': 1, 'title':'Thriller','author':'Michael J.'}" + 
            "]"));
    }

}