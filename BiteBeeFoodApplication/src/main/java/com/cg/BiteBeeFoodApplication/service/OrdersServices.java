package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Orders;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.OrdersRepository;

@Service
public class OrdersServices {
	@Autowired
	OrdersRepository repo;
	//1.save order
	public void saveOrder(Orders order) {
		repo.save(order);
	}
	//2.update order
	public void updateOrder(int id, Orders order) {
		Orders o=repo.findById(id).get();
		o.setoName(order.getoName());
		o.setoPrice(order.getoPrice());
		o.setoQuantity(order.getoQuantity());
		o.setOrderDate(order.getOrderDate());
		o.setTotalAmount(order.getTotalAmount());
		o.setUser(order.getUser());
		repo.save(o);
	}
	public void deleteOrder(int id) {
		repo.deleteById(id);
	}
	public List<Orders> getOrders(){
		List<Orders> list =repo.findAll();
		return list;
		
	}
	public List<Orders> getOrdersForUser(User user){
		return repo.findOrdersByUser(user);
	}
	//6.GET ORDER BY ID
	public Orders getOrder(int id) {
		Orders order = repo.findById(id).get();
		return order;
	}

}
