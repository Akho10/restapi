package com.test.example.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.test.example.entity.PersonEntity;
import com.test.example.repo.PersonRepository;
import com.test.example.response.PersonResponse;

@Service
public class PersonService {
	
	@Autowired
	private PersonRepository personRepository;
	
    RestTemplate restTemplate = new RestTemplate();
	
	//getAll
	public List<PersonEntity> getAll() {
		return personRepository.findAll();
	}
	//getById
	public PersonResponse getPerson(int personId) {
		final String uri = "http://localhost:8082/webapitwo/hobby/{personId}";
        
        Map<String, Integer> params = new HashMap<String, Integer>();
        params.put("personId", personId);
        
        String result = restTemplate.getForObject(uri, String.class, params);
        PersonEntity pe=personRepository.findById(personId).get();
        PersonResponse pr=new PersonResponse();
        pr.setPersonId(pe.getPersonId());
        pr.setName(pe.getName());
        pr.setAge(pe.getAge());
        pr.setHobby(result);
       
       return pr;
   }   
	//add
	public PersonEntity addPerson(PersonEntity person) {
		return personRepository.save(person);
	}

}
