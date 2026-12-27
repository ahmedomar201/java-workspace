package com.example.universitytask.repositories;

import com.example.universitytask.errors.exceptions.RegisterException;
import com.example.universitytask.models.entities.Student;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Contract to interact with the DB throw CRUD operations.
 *
 * @author Ahmned
 * @see StudentRepositoryImp
 */

@Repository
public interface StudentRepository  {

    Optional<Student> findByEmail(String email) throws RegisterException;

    Optional<Student> findById(UUID id) throws RegisterException;

    Collection<Student> findAllSortedByAge();

    Collection<Student> findAllSucceeded();


    /**
     * Delete Student by the primary key.
     * @param id The Primary Key and must not be {@literal null}.
     */
    @Transactional
    @Modifying
    @Query(value = "UPDATE Student s SET s.isArchived = TRUE, s.isLoggedIn = FALSE WHERE s.id = :id")
    void delete(@Param("id") @NonNull UUID id);;

    /**
     * Delete All students from the DB.
     */
    @Transactional
    @Modifying
    @Query(value = "UPDATE Student s SET s.isArchived = TRUE, s.isLoggedIn = FALSE")
    void deleteAll();


    /**
     * Update Student in the DB.
     *
     * @param student new student need to be updated.
     */
    @Transactional
    @Modifying
    @Query("""
            UPDATE Student s
            SET s.fullName = :#{#student.fullName},
                s.age = :#{#student.age},
                s.email = :#{#student.email},
                s.password = :#{#student.password},
                s.isLoggedIn = :#{#student.isLoggedIn()},
                s.score = :#{#student.score},
                s.finalScore = :#{#student.finalScore},
                s.createdAt = :#{#student.createdAt}
            WHERE s.id = :#{#student.id}
            """)
    void update(@Param("student") Student student);

//    List<Student> findAllByFullNameAndAgeGreaterThan(String fullName, int ageIsGreaterThan);
//
//    @EntityGraph(attributePaths = "address")
//    List<Student> findAllByIsArchivedIsFalse();
//
//    List<Student> findAllByIsArchivedIsFalseOrderByAgeAsc();
//
//    @EntityGraph(attributePaths = "address")
//    Optional<Student> findByEmailAndIsArchivedIsFalse(String email);

    Collection<Student> findAllPagination(int page, int pageSize);

    void save(Student student);

}
