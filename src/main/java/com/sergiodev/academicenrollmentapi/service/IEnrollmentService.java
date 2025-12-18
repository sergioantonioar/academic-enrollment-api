package com.sergiodev.academicenrollmentapi.service;

import com.sergiodev.academicenrollmentapi.model.Enrollment;

import java.util.List;
import java.util.Map;

public interface IEnrollmentService extends ICRUD<Enrollment, Integer> {

    Map<String, List<String>> getCoursesWithStudents();

}
