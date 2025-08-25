package tech.vishal.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.vishal.order.Order;
import tech.vishal.service.OrderService;


@RestController
@RequestMapping("/api/orders")
public class OrderRest {
	
	  @Autowired
	    private OrderService orderService;

	    @GetMapping("/all")
	    public ResponseEntity<List<Order>> getAllOrders() {
	        return new ResponseEntity<>(orderService.getAllOrders(), HttpStatus.OK);
	    }

	    @PostMapping("/register")
	    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
	        return new ResponseEntity<>(orderService.createOrder(order), HttpStatus.CREATED);
	    }
	
	
}
