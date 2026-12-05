
package com.example.demo.DAO;

import org.springframework.stereotype.Component;
import java.util.*;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repo;

    public StudentDAO(StudentRepository repo) {
        this.repo = repo;
    }

    public StudentEntity Addnewstudent(StudentEntity student) {
        return repo.save(student);
    }

    public List<StudentEntity> GetAllstudents() {
        return repo.findAll();
    }

    public StudentEntity GetAllstudentsbyId(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public StudentEntity UpdatestudentsbyId(Long id, StudentEntity student) {

        StudentEntity oldData = repo.findById(id).orElseThrow();

        oldData.setName(student.getName());
        oldData.setEmail(student.getEmail());
        oldData.setPhone(student.getPhone());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());

        return repo.save(oldData);
    }

    public void deletestudentbyId(Long id) {
        repo.deleteById(id);
    }
}
