package com.example.universitytask.models.entities;

import com.example.universitytask.errors.exceptions.LogoutException;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Data
@Entity
@NoArgsConstructor
@Table(name = "students")

public class Student {
    @Id
    @Column(updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "full_name", length = 31, nullable = false)
    private String fullName;

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "is_login", nullable = false)
    private boolean isLoggedIn;

    @Column(name = "score")
    private float score;

    @Column(name = "final_score")
    private float finalScore;

    @Column(name = "created_at")
    private Timestamp createdAt;

    @Column(name = "is_archived", nullable = false)
    private boolean isArchived;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    public void login() {
        isLoggedIn = true;
    }

    public void logout() {
        if (!isLoggedIn) {
            throw new LogoutException("Student not logged in");
        }

        isLoggedIn = false;
    }

    @Override
    public String toString() {
        return "Student{" +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", password=**********" +
                ", isLoggedIn=" + isLoggedIn +
                ", score=" + score +
                ", finalScore=" + finalScore +
                '}';
    }

    private Student(StudentBuilder builder) {
        this.id = builder.id;
        this.fullName = builder.fullName;
        this.age = builder.age;
        this.email = builder.email;
        this.password = builder.password;
        this.isLoggedIn = builder.isLoggedIn;
        this.score = builder.score;
        this.finalScore = builder.finalScore;
        this.createdAt = builder.createdAt;
        this.isArchived = builder.isArchived;
        this.address = builder.address;
    }

    public static StudentBuilder builder() {
        return new StudentBuilder();
    }

    public static class StudentBuilder {

        private UUID id;

        private String fullName;

        private int age;

        private String email;

        private String password;

        private boolean isLoggedIn;

        private float score;

        private float finalScore;

        private Timestamp createdAt;

        private boolean isArchived;

        private Address address;


        public StudentBuilder id(UUID id) {
            this.id = id;
            return this;
        }

        public StudentBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public StudentBuilder age(int age) {
            this.age = age;
            return this;
        }

        public StudentBuilder email(String email) {
            this.email = email;
            return this;
        }

        public StudentBuilder password(String password) {
            this.password = password;
            return this;
        }

        public StudentBuilder isLoggedIn(boolean isLoggedIn) {
            this.isLoggedIn = isLoggedIn;
            return this;
        }

        public StudentBuilder score(float score) {
            this.score = score;
            return this;
        }

        public StudentBuilder finalScore(float finalScore) {
            this.finalScore = finalScore;
            return this;
        }

        public StudentBuilder createdAt(Timestamp createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public StudentBuilder isArchived(boolean isArchived) {
            this.isArchived = isArchived;
            return this;
        }

        public StudentBuilder address(Address address) {
            this.address = address;
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }
}
