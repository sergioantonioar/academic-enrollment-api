package com.sergiodev.academicenrollmentapi.dto;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDTO {

    private Integer idEnrollment;

    @NotNull
    private LocalDateTime enrollmentDate;

    @NotNull
    @JsonIncludeProperties({"idStudent"})
    private StudentDTO student;

    @NotNull
    private boolean status;

    @NotNull
    @JsonManagedReference
    private List<EnrollmentDetailDTO> details;

}
