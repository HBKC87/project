package com.example.demo.group;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@IdClass(GroupFuncPK.class)
@Entity
@Table(name="HAN_GROUP")
@AllArgsConstructor
@NoArgsConstructor
public class HanGroup implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name="GROUP_ID")
	private String groupid;
	
	@Id
	@Column(name="FUNC_ID")
	private String funcid;
	
	@Column(name="AUTH_TYPE")
	private String authtype;
	
	@Column(name="cdate")
	private Timestamp cdate;

}