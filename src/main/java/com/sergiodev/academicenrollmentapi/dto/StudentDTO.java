package com.sergiodev.academicenrollmentapi.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    private Integer idStudent;

    @NotNull
    @Size(min = 3 ,max = 25)
    private String firstName;

    @NotNull
    @Size(min = 4 ,max = 25)
    private String lastName;

    @NotNull
    @Pattern( regexp = "^\\d{8}$")
    private String cardId;

    @Max(value = 100)
    @Min(value = 1)
    private Integer age;
}
