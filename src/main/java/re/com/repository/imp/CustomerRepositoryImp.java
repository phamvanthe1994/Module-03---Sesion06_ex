package re.com.repository.imp;

import org.springframework.stereotype.Repository;
import re.com.model.Customer;
import re.com.repository.CustomerRepository;
import re.com.util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

@Repository
public class CustomerRepositoryImp implements CustomerRepository {
    @Override
    public Customer login(String username, String password) {
        Connection conn = null;
        CallableStatement callSt = null;
        Customer customer = null;
        try {
            conn = ConnectionDB.OpenConnection();
            callSt = conn.prepareCall("{call login(?,?)}");
            callSt.setString(1, username);
            callSt.setString(2, password);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                customer = new Customer();
                customer.setId(rs.getLong(1));
                customer.setUsername(rs.getString(2));
                customer.setPassword(rs.getString(3));
                customer.setAddress(rs.getString(4));
                customer.setGender(rs.getString(5));
                customer.setEmail(rs.getString(6));
                customer.setRole(Customer.role.valueOf(rs.getString("role")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.CloseConnection(conn, callSt);
        }
        return customer;
    }
}
