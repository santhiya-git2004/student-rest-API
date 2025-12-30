package com.example.studentrest_API.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private Map<Integer, com.example.studentrest_API.model.User> studentMap = new HashMap<>();

    public String addStudent(com.example.studentrest_API.model.User student) {
        studentMap.put(student.getId(), student);
        return "Student added";
    }

    public com.example.studentrest_API.model.User getStudent(int id) {
        return studentMap.get(id);
    }

    public Collection<com.example.studentrest_API.model.User> getAllStudents() {
        return studentMap.values();
    }

    public String updateStudent(int id, com.example.studentrest_API.model.User student) {
        studentMap.put(id, student);
        return "Student updated";
    }

    public String deleteStudent(int id) {
        studentMap.remove(id);
        return "Student deleted";
    }
}



