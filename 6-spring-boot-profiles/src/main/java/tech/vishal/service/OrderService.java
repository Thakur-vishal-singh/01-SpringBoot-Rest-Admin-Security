package tech.vishal.service;

import java.util.List;

import tech.vishal.order.Order;

public interface OrderService {

	
    public List<Order> getAllOrders();
	
        public Order createOrder(Order order);
	
}
