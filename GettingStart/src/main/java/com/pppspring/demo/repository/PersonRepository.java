package com.pppspring.demo.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.Repository;

import com.pppspring.demo.entity.Person;

//@Repository
public interface PersonRepository extends CrudRepository<Person, Long> {
// 런타임때 구현체를 프록시로 만들어서 사용

	
	// 이렇게 선언하지 않아도 런타임에 다 만들어줌
//	Person save(Person person);
//
//	Optional<Person> findById(long id);
}