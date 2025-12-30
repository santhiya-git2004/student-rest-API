package com.example.studentrest_API.controller;
//package com.springboot.StudentDetails.controller;



import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentrest_API.model.User;
import com.example.studentrest_API.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // POST - Add student
    @PostMapping
    public String addStudent(@RequestBody User student) {
        return studentService.addStudent(student);
    }

    // GET - Get student by id
    @GetMapping("/{id}")
    public User getStudent(@PathVariable int id) {
        return studentService.getStudent(id);
    }

    // GET - Get all students
    @GetMapping
    public Collection<User> getAllStudents() {
        return studentService.getAllStudents();
    }

    // PUT - Update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody User student) {
        return studentService.updateStudent(id, student);
    }

    // DELETE - Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }
}
