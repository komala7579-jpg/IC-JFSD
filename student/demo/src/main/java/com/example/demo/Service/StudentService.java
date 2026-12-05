
package com.example.demo.Service;

import org.springframework.stereotype.Service;
import java.util.*;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity Addstudent(StudentEntity student) {
        return dao.Addnewstudent(student);
    }

    public List<StudentEntity> GetAllstudents() {
        return dao.GetAllstudents();
    }

    public StudentEntity GetAllstudentsbyId(Long id) {
        return dao.GetAllstudentsbyId(id);
    }

    public StudentEntity UpdatestudentbyId(Long id, StudentEntity student) {
        return dao.UpdatestudentsbyId(id, student);
    }

    public void deletestudentbyId(Long id) {
        dao.deletestudentbyId(id);
    }
}
