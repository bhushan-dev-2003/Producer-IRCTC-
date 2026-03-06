package com.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table
public class Consumer {

	
	private String name;
	private String email;
	private String from;
	private String to;
	private String trainNo;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getTrainNo() {
		return trainNo;
	}
	public void setTrainNo(String trainNo) {
		this.trainNo = trainNo;
	}
	public Consumer(String name, String email, String from, String to, String trainNo) {
		super();
		this.name = name;
		this.email = email;
		this.from = from;
		this.to = to;
		this.trainNo = trainNo;
	}
	public Consumer() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Consumer [name=" + name + ", email=" + email + ", from=" + from + ", to=" + to + ", trainNo=" + trainNo
				+ "]";
	}
	 
	
	
	
}
