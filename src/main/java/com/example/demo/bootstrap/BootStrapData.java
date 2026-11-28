package com.example.demo.bootstrap;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (customerRepository.count() <= 1) {

            Division division = divisionRepository.findAll().stream().findFirst().orElse(null);

            Customer customer1 = new Customer();
            customer1.setFirstName("Elena");
            customer1.setLastName("Rostova");
            customer1.setAddress("245 Grand Concourse");
            customer1.setPostal_code("10451");
            customer1.setPhone("(718) 555-0142");
            customer1.setDivision(division);
            customerRepository.save(customer1);

            Customer customer2 = new Customer();
            customer2.setFirstName("Devon");
            customer2.setLastName("Brooks");
            customer2.setAddress("1420 Pike St");
            customer2.setPostal_code("98101");
            customer2.setPhone("(202) 555-0139");
            customer2.setDivision(division);
            customerRepository.save(customer2);

            Customer customer3 = new Customer();
            customer3.setFirstName("Sophia");
            customer3.setLastName("Chen");
            customer3.setAddress("412 Congress Ave");
            customer3.setPostal_code("78701");
            customer3.setPhone("(512) 555-0164");
            customer3.setDivision(division);
            customerRepository.save(customer3);

            Customer customer4 = new Customer();
            customer4.setFirstName("Liam");
            customer4.setLastName("O'Connor");
            customer4.setAddress("1509 Ocean Dr");
            customer4.setPostal_code("33139");
            customer4.setPhone("(305) 555-0127");
            customer4.setDivision(division);
            customerRepository.save(customer4);

            Customer customer5 = new Customer();
            customer5.setFirstName("Nadia");
            customer5.setLastName("Okafor");
            customer5.setAddress("725 Hennepin Ave");
            customer5.setPostal_code("55403");
            customer5.setPhone("(612) 555-0160");
            customer5.setDivision(division);
            customerRepository.save(customer5);
        }
    }
}
