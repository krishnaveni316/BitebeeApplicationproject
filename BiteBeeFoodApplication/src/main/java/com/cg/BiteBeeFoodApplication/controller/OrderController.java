package com.cg.BiteBeeFoodApplication.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cg.BiteBeeFoodApplication.count.Logic;
import com.cg.BiteBeeFoodApplication.entity.Orders;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.service.OrdersServices;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {
	@Autowired
	OrdersServices services;
	//1.Place Order
		@PostMapping("/product/order")
		public String placeOrder(@ModelAttribute Orders order, HttpSession session, Model model) {

			User user = (User) session.getAttribute("loggedUser");

			double totalAmount = Logic.counTotal(order.getoPrice(), order.getoQuantity());

			order.setTotalAmount(totalAmount);
			order.setOrderDate(new Date());
			order.setUser(user);

			services.saveOrder(order);

			model.addAttribute("amount", totalAmount);

			return "Order_success";
		}

}
