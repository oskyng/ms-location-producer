package com.osanzana.mslocationproducer.controller;

import com.osanzana.mslocationproducer.dto.VehicleLocationDTO;
import com.osanzana.mslocationproducer.service.LocationProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationProducerService service;

    @PostMapping
    public ResponseEntity<Void> publish(@RequestBody VehicleLocationDTO dto) {
        service.send(dto);
        return ResponseEntity.accepted().build();
    }
}
