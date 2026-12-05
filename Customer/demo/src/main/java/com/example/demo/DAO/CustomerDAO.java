package com.example.demo.DAO;

import org.springframework.stereotype.Component;
import java.util.*;
import com.example.demo.Model.CustomerEntity;
import com.example.demo.Repository.CustomerRepository;

@Component 
public class CustomerDAO {
    private final CustomerRepository repo;
    public CustomerDAO(CustomerRepository repo){
        this.repo=repo;
    }
    public CustomerEntity Addnewcustomer(CustomerEntity customer){
        return repo.save(customer);
        }
    public List<CustomerEntity> GetAllcustomers(){
        return repo.findAll();
    }
    public CustomerEntity GetAllcustomersbyId(int id){
        return repo.findById(id).get();
    }
    public CustomerEntity UpdatecustomersbyId(int id, CustomerEntity customer){
        CustomerEntity oldData=repo.findById(id).orElseThrow();
        oldData.setCustomerName(customer.getCustomerName());
        oldData.setEmail(customer.getEmail());
        oldData.setPhone(customer.getPhone());
        oldData.setCity(customer.getCity());
        oldData.setAddress(customer.getAddress());
        oldData.setCustomerType(customer.getCustomerType());
        return repo.save(oldData);
    }
    public void deletebyid(int id){
        repo.deleteById(id);
    }
   
}

