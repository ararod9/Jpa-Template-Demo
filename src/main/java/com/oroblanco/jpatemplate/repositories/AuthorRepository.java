package com.oroblanco.jpatemplate.repositories;

import com.oroblanco.jpatemplate.domain.entities.AuthorEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends CrudRepository<AuthorEntity, Long>{

    Iterable<AuthorEntity> ageLessThan(int age);

//    @Query("SELECT a from Author a WHERE a.age > ?1")
//    Iterable<AuthorEntity> findAuthorsWithAgeGreaterThan(int age);
}
