package com.sergiodev.academicenrollmentapi.service.impl;

import com.sergiodev.academicenrollmentapi.model.Course;
import com.sergiodev.academicenrollmentapi.repo.ICourseRepo;
import com.sergiodev.academicenrollmentapi.repo.IGenericRepo;
import com.sergiodev.academicenrollmentapi.service.ICourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends CRUDimpl<Course, Integer> implements ICourseService {

    private final ICourseRepo repo;

    @Override
    protected IGenericRepo<Course, Integer> getRepo() {
        return repo;
    }
}
