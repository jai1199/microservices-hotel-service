package com.micro.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Hotel 
{
	@Id
  private String hid;
  private String name;
  private String location;
  private String about;
public String getHid() {
	return hid;
}
public void setHid(String hid) {
	this.hid = hid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public String getAbout() {
	return about;
}
public void setAbout(String about) {
	this.about = about;
}
public Hotel(String hid, String name, String location, String about) {
	super();
	this.hid = hid;
	this.name = name;
	this.location = location;
	this.about = about;
}
public Hotel() {
	super();
}
@Override
public String toString() {
	return "Hotel [hid=" + hid + ", name=" + name + ", location=" + location + ", about=" + about + "]";
}
  
}
