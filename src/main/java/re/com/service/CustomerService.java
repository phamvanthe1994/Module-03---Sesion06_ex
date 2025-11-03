package re.com.service;

import re.com.model.Customer;

public interface CustomerService {
    public Customer login(String username, String password);
}
