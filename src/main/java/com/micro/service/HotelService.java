package com.micro.service;

import java.util.List;

import com.micro.entity.Hotel;

public interface HotelService 
{
   Hotel savehotel(Hotel hotel);
   
   List<Hotel> getallhotel();
   
   Hotel getsinglehotel(String hid);
   
   Hotel Updatehotel(Hotel hotel, String hid);
   
   void deletehotel(String hid);
}
