package com.example.demo.group;

import java.sql.Timestamp;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class GroupService {
	
	private Timestamp getTaipeiCurrentTimestamp() {
	    return Timestamp.from(ZonedDateTime.now(ZoneId.of("Asia/Taipei")).toInstant());
	}
	
	@Autowired
	private HanGroupRepository GroupR;
	
	public List<HanGroup>findAll() {
        return GroupR.findAll();
    }
	
	public HanGroup findById(SearchRequest rq) {
		GroupFuncPK temPk=new GroupFuncPK(rq.getGroupid(),rq.getFuncid());
		return GroupR.findById(temPk).orElse(null);
	}
	
	public Page<HanGroup> pageSearchAll(){
		return GroupR.findAll(PageRequest.of(0,5));
	}
	
	public String create(CreatrGroup rq) {
		try {
			GroupFuncPK temPk = new GroupFuncPK(rq.getGroupid(),rq.getFuncid());
			if (GroupR.findById(temPk).isPresent()) {
	            return "資料已存在";
	        }
			Timestamp currentDate = getTaipeiCurrentTimestamp();
			HanGroup addData = new HanGroup(rq.getGroupid(),rq.getFuncid(),rq.getAuthtype(),currentDate);
	        GroupR.save(addData);
	    } catch (Exception e) {
	        return "fail";
	    }
	    return "done";
	}

	public String update(CreatrGroup rq) {
		try {
			GroupFuncPK temPk = new GroupFuncPK(rq.getGroupid(),rq.getFuncid());
			if (!GroupR.findById(temPk).isPresent()) {
	            return "資料不存在";
	        }
			Timestamp currentDate = getTaipeiCurrentTimestamp();
			HanGroup addData = new HanGroup(rq.getGroupid(),rq.getFuncid(),rq.getAuthtype(),currentDate);
	        GroupR.save(addData);
	    } catch (Exception e) {
	        return "fail";
	    }
	    return "done";
	}
	
	public String delete(CreatrGroup rq) {
		try {
			GroupFuncPK temPk = new GroupFuncPK(rq.getGroupid(), rq.getFuncid());
			if (!GroupR.findById(temPk).isPresent()) {
	            return "資料不存在";
	        }
			GroupR.deleteById(temPk);
		}catch(Exception e) {
			return "fail";
		}
		return "done";	
	}
}