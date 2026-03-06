package com.api.service;

import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.api.entity.Consumer;
import com.api.entity.Ticket;
import com.api.reprository.ConsumerReprository;

@Service
public class ConsumerService {

	@Autowired
	private ConsumerReprository consumerReprository;
	
	public Ticket bookticket(Consumer c)
	{
		Ticket t = new Ticket();
		
		Random r = new Random();
		int id = r.nextInt();
		
		t.setTicketid(id);	
		BeanUtils.copyProperties(c, t);
		
		Ticket save = consumerReprository.save( t);
		
		
		return save;
		
		
		

		
	}
	
	
}
