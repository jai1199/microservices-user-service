package com.micro.serviceimpl;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.micro.exceptionhandler.ResourceNotFoundException;
import com.micro.external.Rating;
import com.micro.externalservice.RatingService;
import com.micro.repository.UserRepository;
import com.micro.service.UserService;
import com.micro.user.User;
@Service
public class UserServiceImple implements UserService
{
   @Autowired
   private UserRepository repo; 
   
   @Autowired
   private RatingService ratingservice;
   //communication
   public User getUserWithHotels(User user) {

       // Example: manually calling 2 rating
       Rating r1 = ratingservice.getRating("4761c80a-c04f-492c-957d-77e56646b49d");
       Rating r2 = ratingservice.getRating("a1ef2c25-c397-4d24-a9ad-b51a225a2873");

       List<Rating> ratings = new ArrayList<>();
       ratings.add(r1);
       ratings.add(r2);

       // attach hotels to user
       user.setRating(ratings);

       return user;
   }
   
	@Override
	public User saveuser(User user) 
	{
		//generating random user id
		String randonuserid = UUID.randomUUID().toString();
		user.setUid(randonuserid);
		
		User user1 = repo.save(user);
		return user1;
	}

	@Override
	public List<User> getalluser() {
		List<User>user2 = repo.findAll();
		return user2;
	}

	@Override
	public User getsingleuser(String uid) {
		 //1.Get user from DB
		User user =repo.findById(uid)
			.orElseThrow(()->new ResourceNotFoundException("user with the given id is not found on server"+uid));
		return user;
	}

	@Override
	public User updateuser(User user, String uid) {
		
		return repo.save(user);
	}

	@Override
	public void deleteuser(String uid) {
       repo.deleteById(uid);
}
	
}
