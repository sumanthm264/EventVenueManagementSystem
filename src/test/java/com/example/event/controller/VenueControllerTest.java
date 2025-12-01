package com.example.event.controller;

import com.example.event.model.Venue;
import com.example.event.service.VenueService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VenueController.class)
public class VenueControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private VenueService venueService;

    @Test
    void listVenues_returnsView() throws Exception {
        when(venueService.getAvailableVenues()).thenReturn(List.of());

        mockMvc.perform(get("/venues"))
                .andExpect(status().isOk())
                .andExpect(view().name("venues"))
                .andExpect(model().attributeExists("venues"));
    }
}
