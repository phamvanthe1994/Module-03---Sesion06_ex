package re.com.repository;

import re.com.model.Customer;

public interface CustomerRepository {
    public Customer login(String username, String password);

}
