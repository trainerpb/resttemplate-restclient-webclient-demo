package com.soham.selfteaching.springboot.service;

import com.soham.selfteaching.springboot.model.Student;
import com.soham.selfteaching.springboot.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class StudentCrudServiceImpl {
    private  final StudentRepository studentRepository;

    public Student save(Student student){
        return studentRepository.save(student);
    }

    public Optional<Student> findById(Long id){
        return studentRepository.findById(id);
    }

    public Iterable<Student> findAll(){
        return studentRepository.findAll();
    }

}
