package cl.duoc.ms_customer_bff.Controller;

import cl.duoc.ms_customer_bff.Model.Customer;
import cl.duoc.ms_customer_bff.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CustomerController {


    @Autowired
    CustomerService customerService;

    @GetMapping("/customers")
    public List<Customer> getCustomers() {
        return customerService.getCustomers();

    }

    @GetMapping("/customer")

    public Customer getCustomer() {

        return customerService.getCustomer();
    }
}