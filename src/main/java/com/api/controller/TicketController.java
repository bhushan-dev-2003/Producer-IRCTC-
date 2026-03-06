package com.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.api.entity.Consumer;
import com.api.entity.Ticket;
import com.api.service.ConsumerService;

@RestController
public class TicketController {

	@Autowired
	private ConsumerService consumerService;
	
	@PostMapping("/book-ticket")
	public Ticket bookticket(@RequestBody Consumer c)
	{
		
		Ticket bookticket = consumerService.bookticket(c);
		
		return bookticket;
	}
	
}
