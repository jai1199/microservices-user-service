package com.micro.service;

import java.util.List;
import com.micro.user.User;

public interface UserService 
{
  User saveuser(User user);
  List<User> getalluser();
  User getsingleuser(String uid);
  User updateuser(User user, String uid);
  void deleteuser(String uid);
  
}
