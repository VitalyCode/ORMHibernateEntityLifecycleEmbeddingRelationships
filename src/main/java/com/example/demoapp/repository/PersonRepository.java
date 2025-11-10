package com.example.demoapp.repository;

import com.example.demoapp.entity.Person;
import com.example.demoapp.entity.PersonPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonPK> {

    List<Person> findAllByCityOfLiving(String city);
}
