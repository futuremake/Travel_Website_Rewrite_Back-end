package ernest.travel_website_rewrite.bootstrap;

import ernest.travel_website_rewrite.dao.CustomerRepository;
import ernest.travel_website_rewrite.dao.DivisionRepository;
import ernest.travel_website_rewrite.entities.Customer;
import ernest.travel_website_rewrite.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private CustomerRepository customerRepository;
    private DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository){
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    public void run(String... args) throws Exception {

        if (customerRepository.count() == 1){

            Division division = divisionRepository.getReferenceById(4L);

            // Customer Spongebob
            Customer c = new Customer();
            c.setFirstName("SpongeBob");
            c.setLastName("Squarepants");
            c.setAddress("1 Conch Drive");
            c.setPostal_code("12345");
            c.setPhone("1234567890");
            c.setDivision(division);
            customerRepository.save(c);

            // Customer Patrick
            c = new Customer();
            c.setFirstName("Patrick");
            c.setLastName("Seastar");
            c.setAddress("3 Conch Drive");
            c.setPostal_code("12347");
            c.setPhone("1234567892");
            c.setDivision(division);
            customerRepository.save(c);

            // Customer Sandy
            c = new Customer();
            c.setFirstName("Sandy");
            c.setLastName("Cheeks");
            c.setAddress("4 Conch Drive");
            c.setPostal_code("12348");
            c.setPhone("1234567893");
            c.setDivision(division);
            customerRepository.save(c);

            // Customer Krabs
            c = new Customer();
            c.setFirstName("Eugine");
            c.setLastName("Krabs");
            c.setAddress("1 Coral Avenue");
            c.setPostal_code("12349");
            c.setPhone("1234567894");
            c.setDivision(division);
            customerRepository.save(c);

            // Customer Squidward
            c = new Customer();
            c.setFirstName("Squidward");
            c.setLastName("Tentacles");
            c.setAddress("2 Conch Drive");
            c.setPostal_code("12346");
            c.setPhone("1234567891");
            c.setDivision(division);
            customerRepository.save(c);

        }
    }
}