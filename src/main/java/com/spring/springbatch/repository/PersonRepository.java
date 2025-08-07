package com.spring.springbatch.repository;

import com.spring.springbatch.Entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository  extends JpaRepository<Person,Long > {
}
