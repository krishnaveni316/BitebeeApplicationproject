package com.cg.BiteBeeFoodApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.service.UserServices;

@Controller
public class UserController {
	@Autowired
	UserServices services;

	// 1.getting add user page
	@GetMapping("/addUser")
	public String addUserPage(Model model) {
		model.addAttribute("user", new User());
		return "Add_User";
	}

	// 2.save user page
	@PostMapping("/addingUser")
	public String addUser(@ModelAttribute User user) {
		services.addUser(user);
		return "redirect:/admin/services";
	}

	// 3.update user page
	@GetMapping("/updateUser/{id}")
	public String updateUserPage(@PathVariable int id, Model model) {
		User user = services.getUser(id);
		model.addAttribute("user", user);
		return "Update_User";
	}

	// 4.update user
	@PostMapping("/updatingUser/{id}")
	public String updateUser(@PathVariable int id, @ModelAttribute User user) {
		services.updateUser(user, id);
		return "redirect:/admin/services";
	}

	// 5.delete user
	@GetMapping("/deleteUser/{id}")
	public String deleteUser(@PathVariable int id) {
		services.deleteUser(id);
		return "redirect:/admin/services";
	}
	//6.register page
	@GetMapping("/register")
	public String registerPage(Model model) {
		model.addAttribute("user", new User());
		return "register";
	}
	//7.save registered page
	@PostMapping("/saveUser")
	public String saveRegistereduser(@ModelAttribute User user, Model model) {
		  // OPTIONAL: prevent duplicate email
        if (services.existByEmail(user.getUemail())) {
            model.addAttribute("error", "Email already exists");
            model.addAttribute("user", user);
            return "register";
        }

		services.addUser(user);
		return "redirect:/Login";
	}

}
