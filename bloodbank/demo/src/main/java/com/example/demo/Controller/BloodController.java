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

import com.example.demo.Model.BloodEntity;
import com.example.demo.Services.BloodService;

@RestController 
@CrossOrigin(origins = "*")
public class  BloodController{
     private final BloodService ser;
    public BloodController(BloodService ser){
        this.ser=ser;
    }
    @PostMapping ("/api/blood-units")
    public BloodEntity Adduni(@RequestBody BloodEntity unit){
        return ser.Addunit(unit);
        }
        @GetMapping ("/api/blood-units")
    public List<BloodEntity> Getunit(){
        return ser.GetAllunit();
    }@GetMapping ("/api/blood-units/{id}")
    public BloodEntity GetAllunitId(@PathVariable int id){
        return ser.GetAllunitbyId(id);
    }@PutMapping ("/api/blood-units/{id}")
      public BloodEntity UpdatebyId(@PathVariable int id,@RequestBody BloodEntity unit){
        return ser.UpdateunitbyId(id, unit);
}@DeleteMapping ("/api/blood-units/{id}")
public void deletebyid(@PathVariable int id){
        ser.deleteunibyid(id);
    }
}
