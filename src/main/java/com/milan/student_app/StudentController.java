package com.milan.student_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.PublicKey;
import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private  StudentRepo studentRepo;
    @GetMapping("/getStudent")
    public List<Student> getStudent(){
        return studentRepo.findAll();
    }

    @RequestMapping("/addStudent")
    public void addStudent(){
        Student s = new Student();
        s.setName("raj");
        s.setAge(32);

        studentRepo.save(s);
    }
}
