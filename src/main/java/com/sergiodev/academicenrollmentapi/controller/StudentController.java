package com.sergiodev.academicenrollmentapi.controller;

import com.sergiodev.academicenrollmentapi.dto.StudentDTO;
import com.sergiodev.academicenrollmentapi.model.Student;
import com.sergiodev.academicenrollmentapi.service.IStudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final IStudentService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> findAll() throws Exception {

        List<StudentDTO> list = service.findAll().stream().map(this::convertToDto).toList();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> findById(@PathVariable Integer id) throws Exception {
        Student obj = service.findById(id);

        return ResponseEntity.ok(convertToDto(obj));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> save(@Valid @RequestBody StudentDTO dto) throws Exception {
        Student obj = service.save(convertToEntity(dto));

        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(obj));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> update(@PathVariable Integer id, @Valid @RequestBody StudentDTO dto) throws Exception {
        Student obj = service.update(id, convertToEntity(dto));

        return ResponseEntity.ok(convertToDto(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) throws Exception {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    //************* Listar estudiantes ordenados de forma descendente por edad usando programación funcional **********
    @GetMapping("/order/age-desc")
    public ResponseEntity<List<StudentDTO>> findAllByAgeDescStudents() throws Exception {
        List<StudentDTO> list = service.findAllByAgeDescStudents().stream().map(this::convertToDto).toList();
        return ResponseEntity.ok(list);
    }




    private StudentDTO convertToDto(Student entity) {
        return mapper.map(entity, StudentDTO.class);
    }

    private Student convertToEntity(StudentDTO dto) {
        return mapper.map(dto, Student.class);
    }

}
