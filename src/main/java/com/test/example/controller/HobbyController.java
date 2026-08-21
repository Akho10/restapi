package com.test.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.example.entity.HobbyEntity;
import com.test.example.service.HobbyService;

@RestController
@RequestMapping(path = "/webapitwo")
public class HobbyController {

    @Autowired
    private HobbyService hobbyService;

    
    @GetMapping("/hobby/{personid}")
    public String findByPersonId(@PathVariable int personid){
        return hobbyService.findByPersonId(personid);
    }

    @PostMapping("/hobby")   
    public void addHobby(@RequestBody HobbyEntity hobby ) {
        hobbyService.addHobby(hobby);
    }

}
