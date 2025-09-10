package myproject.mysocial;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;  
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;




@Controller
public class MysocialController {
    @Autowired
    private MysocialUserRepository userRepository;

    @CrossOrigin(origins = "*")
    @PostMapping("/")
    @ResponseBody
    public Map<String, String> createAccount(@RequestParam String username, @RequestParam String password) {
        MysocialUser user = new MysocialUser();
        user.setUsername(username);
        user.setPassword(password); // In production, hash the password!
        userRepository.save(user);
        System.out.println("User created: " + user);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Account created successfully!");
        System.out.println("received: " + username + ", " + password);
        return response;
    }

    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }
}



