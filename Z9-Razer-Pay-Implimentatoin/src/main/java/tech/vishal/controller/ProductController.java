//package tech.vishal.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import tech.vishal.dto.RazorpayOrderResponse;
//import tech.vishal.entity.Product;
//import tech.vishal.service.ProductService;
//import tech.vishal.service.RazorpayService;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/products")
//@CrossOrigin(origins = "*")
//public class ProductController {
//
//    @Autowired
//    private ProductService productService;
//
//    @Autowired
//    private RazorpayService razorpayService;
//
//    @GetMapping
//    public List<Product> getAllProducts() {
//        return productService.getAllProducts();
//    }
//
//    @GetMapping("/{id}")
//    public Product getProductById(@PathVariable Long id) {
//        return productService.getProductById(id);
//    }
//
//    @PostMapping("/payment/create")
//    public RazorpayOrderResponse createPayment(@RequestParam int amount) throws Exception {
//        return razorpayService.createOrder(amount);
//    }
//}
