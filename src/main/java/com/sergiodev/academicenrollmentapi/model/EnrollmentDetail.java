package com.sergiodev.academicenrollmentapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class EnrollmentDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idEnrollmentDetail;

    @ManyToOne
    @JoinColumn(name = "idEnrollment", nullable = false, foreignKey = @ForeignKey(name = "fk_enrollment_detail_enrollment"))
    private Enrollment enrollment;

    @ManyToOne
    @JoinColumn(name = "idCourse", nullable = false, foreignKey = @ForeignKey(name = "fk_enrollment_detail_course"))
    private Course course;

    @Column(nullable = false)
    private String classroom;
}
