
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Service.StudentService;

@RestController
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService ser;

    public StudentController(StudentService ser) {
        this.ser = ser;
    }

    @PostMapping("/api/students")
    public StudentEntity Addstudent(@RequestBody StudentEntity student) {
        return ser.Addstudent(student);
    }

    @GetMapping("/api/students")
    public List<StudentEntity> Getstudent() {
        return ser.GetAllstudents();
    }

    @GetMapping("/api/students/{id}")
    public StudentEntity GetstudentbyId(@PathVariable Long id) {
        return ser.GetAllstudentsbyId(id);
    }

    @PutMapping("/api/students/{id}")
    public StudentEntity Updatestudent(@PathVariable Long id, @RequestBody StudentEntity student) {
        return ser.UpdatestudentbyId(id, student);
    }

    @DeleteMapping("/api/students/{id}")
    public void deletestudent(@PathVariable Long id) {
        ser.deletestudentbyId(id);
    }
}
