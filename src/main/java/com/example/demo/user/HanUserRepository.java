package com.example.demo.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HanUserRepository extends JpaRepository<HanUser,Integer>{
	
	List<HanUser>findByName(String name);
	List<HanUser> findByNameIsNotNull();
	
	//@Query(value = "SELECT * FROM HAN_USER WHERE AGE >= ?1 ORDER BY AGE Desc"
	//		, nativeQuery = true)
	//List<HanUser>findByAge(Integer age);
	
	@Query(value = "SELECT * FROM HAN_USER WHERE AGE >= :age ORDER BY AGE Desc", nativeQuery = true)
	List<HanUser>findByAge(@Param("age")Integer age);

	@Query(value = "SELECT * FROM HAN_USER WHERE AGE BETWEEN :min AND :max ORDER BY AGE ASC", nativeQuery = true)
	List<HanUser>findByAgeRange(@Param("min") Integer min, @Param("max") Integer max);

	@Query(value = "SELECT * FROM HAN_USER ORDER BY AGE DESC", nativeQuery = true)
	List<HanUser>findAllOrderByAgeDesc();
	
	@Query("SELECT u.age AS age, COUNT(u) AS count FROM HanUser u GROUP BY u.age ORDER BY u.age")
	List<AgeCount>countUsersAge();
	void deleteById(int id);
}