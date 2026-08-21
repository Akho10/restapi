package com.test.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.example.entity.PersonEntity;
import com.test.example.response.PersonResponse;
import com.test.example.service.PersonService;

@RestController
@RequestMapping(path = "/webapione")
public class PersonController {

	@Autowired
	private PersonService personService;
	
	@GetMapping("/person/{personId}")
    public PersonResponse getPerson(@PathVariable int personId){
        return personService.getPerson(personId);
    }

	@PostMapping
	public PersonEntity addPerson(@RequestBody PersonEntity person ) {
        return personService.addPerson(person);
    }

	@GetMapping("/getAll")
	public List<PersonEntity> getAll(){
		return personService.getAll();
	}
}
