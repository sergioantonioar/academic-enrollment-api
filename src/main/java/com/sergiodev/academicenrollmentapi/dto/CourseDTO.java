package com.sergiodev.academicenrollmentapi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {
    private Integer idCourse;

    @NotNull
    @Size(min = 2 ,max = 100)
    private String nameCourse;

    @NotNull
    @Size(min = 2 ,max = 10)
    private String initials;

    @NotNull
    private boolean status;
}
