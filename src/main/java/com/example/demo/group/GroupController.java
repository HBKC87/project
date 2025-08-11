package com.example.demo.group;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/group")
public class GroupController {
	
	@Autowired
	private GroupService groupS;
	
	@GetMapping("/getUser")
	public List<HanGroup>getUser(){
		return groupS.findAll();
	}
	
	@PostMapping("/getOneUser")
	public List<HanGroup>getOneUser(SearchRequest rq){
		return groupS.findAll();
	}
	
	@PostMapping("/pagesear")
    public Page<HanGroup> pageSearchAll() {
    	return groupS.pageSearchAll();
    }
	
	@PostMapping("/create")
	public String create(@RequestBody CreatrGroup rq) {
        return groupS.create(rq);
    }
	
	@PostMapping("/update")
	public String update(@RequestBody CreatrGroup rq) {
        return groupS.update(rq);
    }
	
	@PostMapping("/delete")
	public String delete(@RequestBody CreatrGroup rq) {
        return groupS.delete(rq);
    }

}