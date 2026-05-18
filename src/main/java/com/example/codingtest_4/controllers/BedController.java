package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.Bed;
import com.example.codingtest_4.services.BedService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/beds")
public class BedController
{
    @Autowired
    private BedService bedService;

    @PostMapping
    public ResponseEntity<String> addBed(@Valid @RequestBody Bed bed)
    {
        bedService.addBed(bed);
        return new ResponseEntity<>("Bed added", HttpStatus.CREATED);
    }

    @GetMapping("/{bedId}")
    public ResponseEntity<Bed> findBedById(@PathVariable String bedId)
    {
        Bed bed = bedService.getBedsById(bedId);
        return new ResponseEntity<>(bed,HttpStatus.CREATED);
    }
}

