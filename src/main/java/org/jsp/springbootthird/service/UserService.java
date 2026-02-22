package org.jsp.springbootthird.service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.jsp.springbootthird.dao.UserDao;
import org.jsp.springbootthird.dto.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService
{
	@Autowired
 private UserDao dao;
	
	
	public User saveUser(User user)
	{
		//validation
		
		if(dao.getUserById(user.getId()).isPresent())
		{
			throw new RuntimeException("user aleady present with given id");
			
		}
		User saveUser =dao.saveUser(user);
		return saveUser;
		
	}
	
	public User getUserById(int id)
	{ 
		//Optional<User> user=repository.findById(id);
		//if(user.isPresent())
		//{
			//return user.get();
		//}
		//throw new RuntimeException("UserNotFoundException");
		
		User user=dao.getUserById(id).orElseThrow(()->new RuntimeException("UserNotFound Exception"));
		return user;
	}
	
	public boolean login(String email,String password)
	{
		User user=dao.login(email);
		if(user!=null && user.getPassword().equals(password))
	{
			return true;
	}
		throw new RuntimeException("invalid credentials...");
		
	}
	
	public User deleteUser(User user)
	{
		return dao.deleteUser(user);
	}
	
	public User updateUser(User user)
	{
		return dao.updateUser(user);
	}
	
	public List<User> getAllUsers()
	{
		return dao.getAllUsers();
	}
}
