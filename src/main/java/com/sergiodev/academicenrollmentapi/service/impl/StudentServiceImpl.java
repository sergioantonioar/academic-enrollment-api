package com.sergiodev.academicenrollmentapi.service.impl;

import com.sergiodev.academicenrollmentapi.model.Student;
import com.sergiodev.academicenrollmentapi.repo.IGenericRepo;
import com.sergiodev.academicenrollmentapi.repo.IStudentRepo;
import com.sergiodev.academicenrollmentapi.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl extends CRUDimpl<Student, Integer> implements IStudentService {

    private final IStudentRepo repo;


    @Override
    protected IGenericRepo<Student, Integer> getRepo() {
        return repo;
    }


    @Override
    public List<Student> findAllByAgeDescStudents() {
        return repo.findAll()
                .stream()
                .sorted(Comparator.comparing(Student::getAge).reversed())
                .collect(Collectors.toList());
    }
}
