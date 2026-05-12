package com.micro.serviceimpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro.entity.Hotel;
import com.micro.exceptionhandler.ResourceNotFoundException;
import com.micro.repository.HotelRepository;
import com.micro.service.HotelService;
@Service
public class HotelServiceImpl implements HotelService
{
	@Autowired
	private HotelRepository repository;

	@Override
	public Hotel savehotel(Hotel hotel) {
		String randonid = UUID.randomUUID().toString();
		hotel.setHid(randonid);
		
		return repository.save(hotel);
	}

	@Override
	public List<Hotel> getallhotel() {
		
		return repository.findAll();
	}

	@Override
	public Hotel getsinglehotel(String hid) {
		
		return repository.findById(hid).orElseThrow(()-> new ResourceNotFoundException("this id is not found"+hid));
	}

	@Override
	public Hotel Updatehotel(Hotel hotel, String hid) {
		
		return repository.save(hotel);
	}

	@Override
	public void deletehotel(String hid) {
		repository.deleteById(hid);
		System.out.println("hotel deleted successfully");
		
	}

}
