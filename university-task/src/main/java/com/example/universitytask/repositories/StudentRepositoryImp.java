package com.example.universitytask.repositories;

import com.example.universitytask.errors.exceptions.RegisterException;
import com.example.universitytask.errors.exceptions.StudentException;
import com.example.universitytask.models.entities.Student;
import jakarta.persistence.*;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class StudentRepositoryImp implements StudentRepository {

    private final EntityManager entityManager;

    @Override
    @Transactional
    public Optional<Student> findByEmail(final String email)
            throws StudentException {
        final String sql = "select s from Student s where s.email=:email and s.isArchived= false";

        final TypedQuery<Student> typedQuery = entityManager.createQuery(sql, Student.class);
        typedQuery.setParameter("email", email);

        try {
            return Optional.of(typedQuery.getSingleResult());
        } catch (final NoResultException e) {
            return Optional.empty();
        } catch (final NonUniqueResultException e) {
            throw new StudentException("email already exists");
        }
    }

    @Override
    @Transactional
    public Optional<Student> findById(final UUID id)
            throws RegisterException {
//                return Optional.ofNullable(entityManager.find(Student.class, id));

        final String sql = "select s from Student s where s.id=:id and s.isArchived= false";

        final TypedQuery<Student> typedQuery = entityManager.createQuery(sql, Student.class);
        typedQuery.setParameter("id", id);

        try {
            return Optional.of(typedQuery.getSingleResult());
        } catch (final NoResultException e) {
            return Optional.empty();
        } catch (final NonUniqueResultException e) {
            throw new StudentException("email already exists");
        }
    }

    @Override
    @Transactional
    public Collection<Student> findAllSortedByAge() {

        return entityManager
                .createQuery("select s from Student s where s.isArchived=false order by s.age ASC", Student.class)
                .getResultList();

    }

    @Override
    @Transactional
    public Collection<Student> findAllSucceeded() {
        return entityManager.createQuery(
                        "SELECT s FROM Student s WHERE s.score > s.finalScore * 0.5 "
                                + "AND s.isArchived = FALSE", Student.class)
                .getResultList();

    }

    @Override
    @Transactional
    public void save(final Student student) {
        final String sql = "insert into students " +
                "(id, full_name, age, email, password, is_login, score, final_score, created_at) " +
                "values " +
                "(:id, :fullName, :age, :email, :password, :isLogin, :score, :finalScore, :createdAt)";

        final Query query = entityManager.createNativeQuery(sql);
        query.setParameter("id", student.getId());
        query.setParameter("fullName", student.getFullName());
        query.setParameter("age", student.getAge());
        query.setParameter("email", student.getEmail());
        query.setParameter("password", student.getPassword());
        query.setParameter("isLogin", student.isLoggedIn());
        query.setParameter("score", student.getScore());
        query.setParameter("finalScore", student.getFinalScore());
        query.setParameter("createdAt", student.getCreatedAt());

        query.executeUpdate();
    }

    @Override
    @Transactional
    public void delete(final UUID id) {

        final String sql = "DELETE FROM students WHERE id = :id";
        final Query query = entityManager.createNativeQuery(sql);
        query.setParameter("id", id);
        query.executeUpdate();
    }

    @Override
    @Transactional
    public void deleteAll() {
        final String sql = "DELETE FROM Student s";
        entityManager.createQuery(sql).executeUpdate();
    }

    @Override
    @Transactional
    public void update(final Student student) {
        final String nativeQuery = "UPDATE students SET full_name = :fullName, age = :age, email = :email, " +
                "password = :password, is_login = :isLogin, score = :score, final_score = :finalScore, " +
                "created_at = :createdAt WHERE id = :id";

        final Query query = entityManager.createNativeQuery(nativeQuery);
        query.setParameter("id", student.getId());
        query.setParameter("fullName", student.getFullName());
        query.setParameter("age", student.getAge());
        query.setParameter("email", student.getEmail());
        query.setParameter("password", student.getPassword());
        query.setParameter("isLogin", student.isLoggedIn());
        query.setParameter("score", student.getScore());
        query.setParameter("finalScore", student.getFinalScore());
        query.setParameter("createdAt", student.getCreatedAt());
        query.executeUpdate();
    }

    @Override
    @Transactional
    public void updateAll(final List<Student> students) {

        students.forEach(this::update);

    }
}
