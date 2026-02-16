package com.osanzana.mslocationproducer.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.osanzana.mslocationproducer.dto.VehicleLocationDTO;
import com.osanzana.mslocationproducer.service.LocationProducerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LocationController.class)
class LocationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LocationProducerService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testPublishLocation() throws Exception {
        VehicleLocationDTO dto = new VehicleLocationDTO();
        dto.setVehicleId("BUS-123");
        dto.setLatitud(-33.4489);
        dto.setLongitud(-70.6693);
        dto.setFecha(LocalDateTime.now());

        mockMvc.perform(post("/api/locations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isAccepted());

        verify(service).send(any(VehicleLocationDTO.class));
    }
}
