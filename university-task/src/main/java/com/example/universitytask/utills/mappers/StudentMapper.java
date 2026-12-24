package com.example.universitytask.utills.mappers;

import com.example.universitytask.errors.exceptions.CredentialsException;
import com.example.universitytask.models.dtos.requests.StudentRegister;
import com.example.universitytask.models.dtos.responses.AddressResponse;
import com.example.universitytask.models.dtos.responses.StudentResponse;
import com.example.universitytask.models.entities.Address;
import com.example.universitytask.models.entities.Student;
import com.example.universitytask.utills.times.TimeHelper;

import java.util.Optional;

import static com.example.universitytask.utills.CredentialsHelper.hashPassword;
import static com.example.universitytask.utills.NameBuilder.buildFullName;
import static com.example.universitytask.utills.mappers.AddressMapper.toAddress;
import static com.example.universitytask.utills.mappers.AddressMapper.toAddressResponse;

public final class StudentMapper {

    private StudentMapper() {
        throw new AssertionError("Cannot be instantiated");
    }


    public static StudentResponse toStudentResponse(final Student student) {
        final Optional<AddressResponse> addressResponse=toAddressResponse(student.getAddress());

        return new StudentResponse(student.getFullName(), student.getAge(), student.getEmail(), student.getScore(),
                addressResponse);
    }



    public static Student toNewStudent(final StudentRegister studentRegister) throws CredentialsException {
        final String fullName = buildFullName(studentRegister.firstName(), studentRegister.secondName());
        final String hashedPassword = hashPassword(studentRegister.password());
        final Address address = toAddress(studentRegister.addressRequest());

        return Student.builder()
                .fullName(fullName)
                .age(studentRegister.age())
                .email(studentRegister.email())
                .password(hashedPassword)
                .createdAt(TimeHelper.currentTimestamp())
                .isArchived(false)
                .score(0.0F)
                .finalScore(0.0F)
                .address(address)
                .build();
    }
}
