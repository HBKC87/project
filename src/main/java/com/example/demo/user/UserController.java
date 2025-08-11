package com.example.demo.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService userS;
	
	@GetMapping("/getUser")
	public List<HanUser>getUser() {
        return userS.getAllUser();
    }
	
	@PostMapping("/getUserByName")
	public List<HanUser> getUserByNameSmart(@RequestBody(required = false) String name) {
	    if (name == null || name.trim().isEmpty()) {
	        return userS.getUserByNameIsNotNull();
	    } else {
	        return userS.getUserByName(name);
	    }
	}
	
	@PostMapping("/getUserByAge")
	public List<HanUser>getUserByAge(@RequestBody Integer age) {
        return userS.getUserByAge(age);
    }
	
	@PostMapping("/getUserByAgeRange")
	public List<HanUser>getUserByAgeRange(@RequestBody AgeRangeRequest req) {
	    return userS.getUserByAgeRange(req.getMin(), req.getMax());
	}
	
	@GetMapping("/getAllOrderByAgeDesc")
	public List<HanUser> etAllOrderByAgeDesc() {
	    return userS.getAllOrderByAgeDesc();
	}

	@GetMapping("/getAgeCount")
	public List<AgeCount>getAgeCount() {
	    return userS.getAgeCount();
	}

	@PostMapping("/getOneUser")
	public HanUser getOneUser(@RequestBody String id) {
        return userS.getOneUser(id);
    }
	
	@PostMapping("/create")
	public String create(@RequestBody CreatrRequest request) {
        return userS.create(request);
    }
	
	@PostMapping("/update")
	public String update(@RequestBody CreatrRequest request) {
        return userS.update(request);
    }
	
	@PostMapping("/delete")
	public String delete(@RequestBody CreatrRequest request) {
        return userS.delete(request);
    }
}