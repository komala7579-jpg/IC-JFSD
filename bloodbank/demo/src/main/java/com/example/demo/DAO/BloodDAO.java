package com.example.demo.DAO;

import org.springframework.stereotype.Component;
import java.util.*;
import com.example.demo.Model.BloodEntity;
import com.example.demo.Repository.BloodRepository;

@Component 
public class BloodDAO {
    private final BloodRepository repo;
    public BloodDAO(BloodRepository repo){
        this.repo=repo;
    }
    public BloodEntity Addnewunit(BloodEntity unit){
        return repo.save(unit);
        }
    public List<BloodEntity> GetAllunits(){
        return repo.findAll();
    }
    public BloodEntity GetAllunitsbyId(int id){
        return repo.findById(id).get();
    }
    public BloodEntity UpdateunitsbyId(int id, BloodEntity unit){
        BloodEntity oldData=repo.findById(id).orElseThrow();
        oldData.setBloodGroup(unit.getBloodGroup());
        oldData.setComponentType(unit.getComponentType());
        oldData.setUnitQuantity(unit.getUnitQuantity());
        oldData.setDonorName(unit.getDonorName());
        oldData.setCollectionDate(unit.getCollectionDate());
        oldData.setExpiryDate(unit.getExpiryDate());
        oldData.setExpiryDate(unit.getExpiryDate());
        return repo.save(oldData);
    }
    public void deleteunitbyid(int id){
        repo.deleteById(id);
    }
   
}

