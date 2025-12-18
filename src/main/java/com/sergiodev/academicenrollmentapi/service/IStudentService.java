package com.sergiodev.academicenrollmentapi.service;

import com.sergiodev.academicenrollmentapi.model.Student;

import java.util.List;

public interface IStudentService extends ICRUD<Student, Integer> {

    List<Student> findAllByAgeDescStudents();
}
