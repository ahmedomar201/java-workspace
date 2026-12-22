package com.example.universitytask.repositories;

import com.example.universitytask.errors.exceptions.RegisterException;
import com.example.universitytask.models.entities.Student;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StudentRepository {
    Optional<Student> findByEmail(String email) throws RegisterException;

    Optional<Student> findById(UUID id) throws RegisterException;

    Collection<Student> findAllSortedByAge();

    Collection<Student> findAllSucceeded();

    void save(Student student);

    void delete(UUID id);

    void deleteAll();

    void update(Student student);

    void updateAll(List<Student> students);
}
