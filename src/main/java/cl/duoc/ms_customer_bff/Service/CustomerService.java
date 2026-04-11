package cl.duoc.ms_customer_bff.Service;

import cl.duoc.ms_customer_bff.Model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    public List<Customer> getCustomers() {
        List<Customer> customerList = new ArrayList<>();
        Customer customer1 = new Customer(1, "1-1", "Javiera 1");
        Customer customer2 = new Customer(2, "1-2", "Javiera 2");
        Customer customer3 = new Customer(3, "1-3", "Javiera 3");

        customerList.add(customer1);
        customerList.add(customer2);
        customerList.add(customer3);

        return customerList;

    }

    public Customer getCustomer() {
        Customer customer1 = new Customer(1, "1-1", "Javiera 1");

        return customer1;
    }
    public Customer getCustomerById(int id){
        if(id ==1){
            return new Customer (1,"1-1","Javiera");
        }else if (id ==2){
            return new Customer(2,"1-2","Javiera 2");
        }else{
            return null;
        }
    }
}