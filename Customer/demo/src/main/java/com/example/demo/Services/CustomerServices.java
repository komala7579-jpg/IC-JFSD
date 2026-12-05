package com.example.demo.Services;

import org.springframework.stereotype.Service;
import java.util.*;
import com.example.demo.DAO.CustomerDAO;
import com.example.demo.Model.CustomerEntity;

@Service 
public class CustomerServices {
    private final CustomerDAO dao;
    public CustomerServices(CustomerDAO dao){
        this.dao=dao;
    }
      public CustomerEntity Addcustomer(CustomerEntity customer){
        return dao.Addnewcustomer(customer);
        }
    public List<CustomerEntity> Getcustomers(){
        return dao.GetAllcustomers();
    }
    public CustomerEntity GetcustomersbyId(int id){
        return dao.GetAllcustomersbyId(id);
    }
    public CustomerEntity UpdatecustomerbyId(int id,CustomerEntity customer){
        return dao.UpdatecustomersbyId(id,customer);
    }
    public void delebyid(int id){
        dao.deletebyid(id);
    }
}
