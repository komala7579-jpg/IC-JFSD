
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

import com.example.demo.Model.CustomerEntity;
import com.example.demo.Services.CustomerServices;

@RestController
@CrossOrigin(origins = "*")
public class CustomerController {

    private final CustomerServices services;

    public CustomerController(CustomerServices services) {
        this.services = services;
    }

    @GetMapping
    public String name() {
        return "Komala";
    }

    @PostMapping("/api/customers")
    public CustomerEntity Addcust(@RequestBody CustomerEntity customer) {
        return services.Addcustomer(customer);
    }

    @GetMapping("/api/customers")
    public List<CustomerEntity> Getcust() {
        return services.Getcustomers();
    }

    @GetMapping("/api/customers/{id}")
    public CustomerEntity Getcustbyid(@PathVariable int id) {
        return services.GetcustomersbyId(id);
    }

    @PutMapping("/api/customers/{id}")
    public CustomerEntity Updatecustbyid(@PathVariable int id, @RequestBody CustomerEntity customer) {
        return services.UpdatecustomerbyId(id, customer);
    }

    @DeleteMapping("/api/customers/{id}")
    public void delbyid(@PathVariable int id) {
        services.delebyid(id);
    }
}
