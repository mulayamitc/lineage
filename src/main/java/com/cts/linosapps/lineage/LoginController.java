package com.cts.linosapps.lineage;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/api")
public class LoginController {
	
	@Autowired
	UserService userService;
	@Autowired
	EmployeeService service;
	
	
	
	@PostMapping("/register")
	public String register(@RequestParam String username, @RequestParam String password) {
		User user=new User();
		user.setUsername(username);
		user.setPassword(password);
		userService.register(user);
		return "redirect:/login.html";
	}
  
	@PostMapping("/login")
	public String login(@RequestParam String username, @RequestParam String password) {
		boolean isValidUser=userService.login(username, password);
		 if (isValidUser) {
		        return "redirect:/dashboard.html";
		    } else {
		        return "redirect:/login.html?error";
		    }
	}
	
	
	
	@PostMapping("/uploadXml")
    @ResponseBody
    public String saveEmployee(
            @RequestParam Long id,
            @RequestParam String name,
            @RequestParam String address,
            @RequestParam String designation,
            @RequestParam MultipartFile xmlFile)
            throws IOException {

        service.saveData(
                id,
                name,
                address,
                designation,
                xmlFile);

        return "XML Uploaded Successfully";
    }
}
