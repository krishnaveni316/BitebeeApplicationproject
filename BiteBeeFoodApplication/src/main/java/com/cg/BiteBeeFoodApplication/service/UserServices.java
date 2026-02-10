package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.UserRepository;

@Service
public class UserServices {
	@Autowired
	UserRepository repo;

	public List<User> getAllUser() {
		List<User> list = repo.findAll();
		return list;
	}

	public User getUser(int id) {
		User user = repo.findById(id).get();
		return user;
	}

	public User getUserByEmail(String email) {
		User user = repo.findUserByUemail(email);
		return user;
	}
	public boolean existByEmail(String email) {
		return repo.existsByUemail(email);
	}
	public void addUser(User user) {
		repo.save(user);
	}
	public void updateUser(User user, int id) {
		User u=repo.findById(id).get();
		u.setUemail(user.getUemail());
		u.setUname(user.getUname());
		u.setUnumber(user.getUnumber());
		u.setUpassword(user.getUpassword());
		u.setOrders(user.getOrders());
		repo.save(u);
	}
	public void deleteUser(int id) {
		repo.deleteById(id);
	}
	public boolean validateLoginCredentials(String email, String password) {
		if(email == null || password == null) {
			return false;
		}
		email = email.trim();
		password = password.trim();
		User user = repo.findUserByUemail(email);
		if(user == null) {
			return false;
		}
		return user.getUpassword().equals(password);
	}

}
