package re.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.com.model.Customer;
import re.com.model.UserSession;
import re.com.service.CustomerService;

@Controller
@RequestMapping("/CustomerController")
public class LoginController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(String username, String password, Model model) {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "Không được để trống tài khoản hoặc mật khẩu");
            return "login";
        }

        Customer customer = customerService.login(username, password);
        
        if (customer == null) {
            model.addAttribute("error", "Sai tài khoản hoặc mật khẩu");
            return "login";
        }
        UserSession.customer = customer;

        switch (customer.getRole()) {
            case ADMIN:
                return "admin";
            case USER:
                return "user";
            default:
                model.addAttribute("error", "Phân quyền không hợp lệ");
                return "login";
        }
    }
}
