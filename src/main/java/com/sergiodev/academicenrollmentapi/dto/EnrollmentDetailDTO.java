package com.sergiodev.academicenrollmentapi.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.sergiodev.academicenrollmentapi.model.Course;
import com.sergiodev.academicenrollmentapi.model.Enrollment;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDetailDTO {

    @JsonBackReference
    private EnrollmentDTO enrollment;

    @NotNull
    @JsonIncludeProperties({"idCourse"})
    private CourseDTO course;

    @NotNull
    @Size(min = 1, max = 10)
    private String classroom;
}
