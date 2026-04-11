package cl.duoc.ms_customer_bff.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Customer {

    private int id;
    private String dni;
    private String name;
}
