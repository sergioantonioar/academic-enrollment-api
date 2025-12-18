package com.sergiodev.academicenrollmentapi.service.impl;

import com.sergiodev.academicenrollmentapi.model.Enrollment;
import com.sergiodev.academicenrollmentapi.model.EnrollmentDetail;
import com.sergiodev.academicenrollmentapi.repo.IGenericRepo;
import com.sergiodev.academicenrollmentapi.repo.IEnrollmentRepo;
import com.sergiodev.academicenrollmentapi.service.IEnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl extends CRUDimpl<Enrollment, Integer> implements IEnrollmentService {

    private final IEnrollmentRepo repo;


    @Override
    protected IGenericRepo<Enrollment, Integer> getRepo() {
        return repo;
    }


    @Override
    public Map<String, List<String>> getCoursesWithStudents() {
        Stream<Enrollment> enrollmentStream = repo.findAll().stream();
        Stream<List<EnrollmentDetail>> lsStream = enrollmentStream.map(Enrollment::getDetails);

        Stream<EnrollmentDetail> streamDetail = lsStream.flatMap(Collection::stream);

        return streamDetail.collect(Collectors.groupingBy(
                d -> d.getCourse().getNameCourse(),
                Collectors.mapping(
                        d -> d.getEnrollment().getStudent().getFirstName()+" "+d.getEnrollment().getStudent().getLastName(),
                        Collectors.toList()
                )
        ));

    }
}
