package com.sergiodev.academicenrollmentapi.controller;

import com.sergiodev.academicenrollmentapi.dto.EnrollmentDTO;
import com.sergiodev.academicenrollmentapi.model.Enrollment;
import com.sergiodev.academicenrollmentapi.service.IEnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final IEnrollmentService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<EnrollmentDTO>> findAll() throws Exception {

        List<EnrollmentDTO> list = service.findAll().stream().map(this::convertToDto).toList();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> findById(@PathVariable Integer id) throws Exception {
        Enrollment obj = service.findById(id);

        return ResponseEntity.ok(convertToDto(obj));
    }

    @PostMapping
    public ResponseEntity<EnrollmentDTO> save(@Valid @RequestBody EnrollmentDTO dto) throws Exception {
        Enrollment obj = service.save(convertToEntity(dto));

        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(obj));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> update(@PathVariable Integer id, @Valid @RequestBody EnrollmentDTO dto) throws Exception {
        Enrollment obj = service.update(id, convertToEntity(dto));

        return ResponseEntity.ok(convertToDto(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) throws Exception {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    //************* Mostrar la relación de cursos matriculados y sus estudiantes correspondientes usando programación funcional (sugerencia, usar un Map<K,V>) **********
    @GetMapping("/courses-with-students")
    public ResponseEntity<Map<String, List<String>>> getCoursesWithStudents() throws Exception {
        Map<String, List<String>> result = service.getCoursesWithStudents();
        return ResponseEntity.ok(result);
    }


    private EnrollmentDTO convertToDto(Enrollment entity) {
        return mapper.map(entity, EnrollmentDTO.class);
    }

    private Enrollment convertToEntity(EnrollmentDTO dto) {
        return mapper.map(dto, Enrollment.class);
    }

}
