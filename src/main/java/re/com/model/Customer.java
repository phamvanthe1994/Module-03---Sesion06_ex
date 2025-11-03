package re.com.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Customer {
    private long id;
    private String username;
    private String password;
    private String address;
    private String gender;
    private String email;
    private role role;


    public enum role {
        ADMIN,
        USER
    }
}
