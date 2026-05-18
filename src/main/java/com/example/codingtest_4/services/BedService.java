package com.example.codingtest_4.services;

import com.example.codingtest_4.exceptions.NoBedAvailableException;
import com.example.codingtest_4.models.Bed;
import com.example.codingtest_4.repositories.BedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BedService
{
   @Autowired
    BedRepository bedRepository;
   @Autowired
    MongoTemplate mongoTemplate;

   //adding Beds
    public Bed addBed(Bed bed)
    {
        return bedRepository.save(bed);
    }

    //get all beds
    public List<Bed> getAllBeds()
    {
        return bedRepository.findAll();
    }

    //get Beds By id
    public Bed getBedsById(String bedId)
    {
        return bedRepository.findById(bedId).orElseThrow(()->new NoBedAvailableException("No Bed Availbale by this Bed Id"));
    }
}
