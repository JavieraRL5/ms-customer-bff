package cl.duoc.ms_customer_bff.Controller;

import cl.duoc.ms_customer_bff.Model.Customer;
import cl.duoc.ms_customer_bff.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Customer> getCustomer() {

        Customer Customer = customerService.getCustomer();

        return  new ResponseEntity<>(Customer, HttpStatus.CREATED);
    }
    @GetMapping("/customer/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("id") int id) {
        Customer customer = customerService.getCustomerById(id);

        if (customer != null) {
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/customer")
    public ResponseEntity<String> createCustomer(@RequestBody Customer customer){

        if(customer.getDni().equals("") ||customer.getDni() == null){
            return new ResponseEntity<>("EL DNI NO DEBE ESTAR VACIO", HttpStatus.BAD_REQUEST);
        } else{
            return new ResponseEntity<>("CUSTOMER CREADO", HttpStatus.CREATED);
        }
    }
}