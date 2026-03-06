package com.api.reprository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.entity.Ticket;

public interface ConsumerReprository extends JpaRepository< Ticket , Integer> {

}
