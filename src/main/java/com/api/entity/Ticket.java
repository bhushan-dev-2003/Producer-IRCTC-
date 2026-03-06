package com.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Ticket {

	@Id
	private Integer ticketid;
	
	private String name;
	private String email;
	private String from;
	private String to;
	private String trainNo;
	private String status;
	
	public Integer getTicketid() {
		return ticketid;
	}
	public void setTicketid(Integer ticketid) {
		this.ticketid = ticketid;
	}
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Ticket(Integer ticketid, String name, String email, String from, String to, String trainNo, String status) {
		super();
		this.ticketid = ticketid;
		this.name = name;
		this.email = email;
		this.from = from;
		this.to = to;
		this.trainNo = trainNo;
		this.status = status;
	}
	@Override
	public String toString() {
		return "Ticket [ticketid=" + ticketid + ", name=" + name + ", email=" + email + ", from=" + from + ", to=" + to
				+ ", trainNo=" + trainNo + ", status=" + status + "]";
	}
	
	
	
	
	
}
