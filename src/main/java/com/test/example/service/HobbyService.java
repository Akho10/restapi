package com.test.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.example.entity.HobbyEntity;
import com.test.example.repo.HobbyRepository;

@Service
public class HobbyService {

	@Autowired
	private HobbyRepository hobbyRepository;
	
    public String findByPersonId(int personid){
        return hobbyRepository.findByPersonId(personid);
    }   

    public void addHobby(HobbyEntity hobby){
        hobbyRepository.save(hobby);
    }

    

}
