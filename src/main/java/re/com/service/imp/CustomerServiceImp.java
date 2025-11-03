package re.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.com.model.Customer;
import re.com.repository.CustomerRepository;
import re.com.service.CustomerService;

@Service
public class CustomerServiceImp implements CustomerService {
    // DI vào
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer login(String username, String password) {
        return customerRepository.login(username, password);
    }
}
