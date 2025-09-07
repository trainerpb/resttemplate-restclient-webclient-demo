package com.soham.selfteaching.springboot.controller;

import com.soham.selfteaching.springboot.model.Student;
import com.soham.selfteaching.springboot.service.StudentCrudServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/students")
@Slf4j
@RequiredArgsConstructor
public class StudentCrudController {
    private final StudentCrudServiceImpl studentCrudService;

    @PostMapping("/")
    public Student save(Student student){
        return studentCrudService.save(student);
    }

    @GetMapping("/{id}")
    public Optional<Student> save(@PathVariable("id") Long id){
        
        return studentCrudService.findById(id);
    }
    @GetMapping("/")
    public Iterable<Student> findAll(){
        return studentCrudService.findAll();
    }
}
