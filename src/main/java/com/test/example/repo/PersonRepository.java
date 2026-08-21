package com.test.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.example.entity.PersonEntity;

public interface PersonRepository extends JpaRepository<PersonEntity, Integer> {

}
