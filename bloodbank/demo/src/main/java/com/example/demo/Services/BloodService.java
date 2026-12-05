package com.example.demo.Services;

import org.springframework.stereotype.Service;
import java.util.*;
import com.example.demo.DAO.BloodDAO;
import com.example.demo.Model.BloodEntity;


@Service 
public class BloodService {
    private final BloodDAO dao;
    public BloodService(BloodDAO dao){
        this.dao=dao;
    }
    public BloodEntity Addunit(BloodEntity unit){
        return dao.Addnewunit(unit);
        }
    public List<BloodEntity> GetAllunit(){
        return dao.GetAllunits();
    }
    public BloodEntity GetAllunitbyId(int id){
        return dao.GetAllunitsbyId(id);
    }
    public BloodEntity UpdateunitbyId(int id, BloodEntity unit){
        return dao.UpdateunitsbyId(id, unit);
}
public void deleteunibyid(int id){
        dao.deleteunitbyid(id);
    }
}
