package com.micro.user;

import java.util.ArrayList;
import java.util.List;
import com.micro.external.Rating;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
@Entity
public class User
{
	@Id
  private String uid;
  private String uname;
  private long phno;
  private String email;
  private String about;
  @Transient
  private List<Rating>rating = new ArrayList<>();
  
  public User(String uid, String uname, long phno, String email, String about, List<Rating> rating) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.phno = phno;
		this.email = email;
		this.about = about;
		this.rating = rating;
	}
public User() {
	super();
	// TODO Auto-generated constructor stub
}
public List<Rating> getRating() {
	return rating;
}
public void setRating(List<Rating> rating) {
	this.rating = rating;
}

public String getUid() {
	return uid;
}
public void setUid(String uid) {
	this.uid = uid;
}
public String getUname() {
	return uname;
}
public void setUname(String uname) {
	this.uname = uname;
}
public long getPhno() {
	return phno;
}
public void setPhno(long phno) {
	this.phno = phno;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getAbout() {
	return about;
}
public void setAbout(String about) {
	this.about = about;
}
@Override
public String toString() {
	return "User [uid=" + uid + ", uname=" + uname + ", phno=" + phno + ", email=" + email + ", about=" + about
			+ ", rating=" + rating + "]";
}


}
