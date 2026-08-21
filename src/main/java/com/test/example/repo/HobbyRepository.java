package com.test.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.test.example.entity.HobbyEntity;

public interface HobbyRepository extends JpaRepository<HobbyEntity,Integer> {

	@Query("SELECT h.name FROM HobbyEntity h WHERE h.personId=:personId")
    public String findByPersonId(Integer personId);

}
