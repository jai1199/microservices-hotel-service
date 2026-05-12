package com.micro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel,String>
{

}
