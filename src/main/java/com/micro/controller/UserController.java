package com.micro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.micro.serviceimpl.UserServiceImple;
import com.micro.user.User;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
public class UserController 
{
  @Autowired
  private UserServiceImple service;
  @PostMapping("/user")
  public ResponseEntity<User> createuser(@RequestBody User user)
  {
	return ResponseEntity.status(HttpStatus.CREATED).body(service.saveuser(user));
	  
  }
  @GetMapping("/user")
  public ResponseEntity<List<User>> findalluser()
  {
	return ResponseEntity.ok(service.getalluser()); 
  }
  @GetMapping("/user/{userid}")
  //applying circuit breaker
  @CircuitBreaker(name="ratingbreaker",fallbackMethod = "ratinghotelfallback")
  //@Retry(name = "ratingbreaker", fallbackMethod = "retryFallback")
 public ResponseEntity<User>findsingleuser(@PathVariable("userid") String userid)
 {
	return ResponseEntity.ok(service.getsingleuser(userid));
	 
 }
  //creating fallback method for circuitbreaker
  //the returntype and parameter must be same as method of(circuitbreaker)
  public ResponseEntity<User> ratinghotelfallback(String userid,Exception ex)
  {
	  System.out.println("Fallback triggered due to: " + ex.getMessage());
	  User user = new User();
	    user.setUid(userid);
	    user.setUname("Service Unavailable");
	    user.setAbout("This is fallback response because Rating/Hotel service is down");

	    return ResponseEntity.ok(user);  
  }
  //this fallback method is creatd for retry 
  //public ResponseEntity<User> retryFallback(String userid, Exception ex) {
	 // System.out.println("Fallback triggered due to: " + ex.getMessage());
	  //  User user = new User();
	  //  user.setUid(userid);
	  //  user.setUname("Retry Failed");
	  //  user.setAbout("Service failed after retries");

	   // return ResponseEntity.ok(user);
	//}
  
  @PutMapping("/user/{userid}")
  public ResponseEntity<User>updateuser(@RequestBody User user ,@PathVariable("userid") String userid)
  {
	return ResponseEntity.ok(service.updateuser(user, userid));
	  
  }
  @DeleteMapping("/user/{uid}")
  public ResponseEntity<String>deleteuser(@PathVariable("uid") String uid)
  {
	  service.deleteuser(uid);
	  return ResponseEntity.ok("user deleted successfully");
  }
  //communication
  @GetMapping("/userdetail/{rid}")
  public User getUser(@PathVariable("rid") String rid) {

      // dummy user (or fetch from DB)
      User user = new User();
      user.setUid(rid);
      user.setUname("Jai Prakash");

      return service.getUserWithHotels(user);
	  //we can do like this also
	  //User user = service.getsingleuser(rid);
	  //return service.getUserWithHotels(user);
  }
    
}
