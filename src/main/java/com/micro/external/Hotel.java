package com.micro.external;

public class Hotel 
{
 private String hotelid;
 private String hname;
 private String location;
public String getHotelid() {
	return hotelid;
}
public void setHotelid(String hotelid) {
	this.hotelid = hotelid;
}
public String getHname() {
	return hname;
}
public void setHname(String hname) {
	this.hname = hname;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public Hotel(String hotelid, String hname, String location) {
	super();
	this.hotelid = hotelid;
	this.hname = hname;
	this.location = location;
}
public Hotel() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public String toString() {
	return "Hotel [hotelid=" + hotelid + ", hname=" + hname + ", location=" + location + "]";
}
 
}
