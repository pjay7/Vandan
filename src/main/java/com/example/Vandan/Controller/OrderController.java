package com.example.Vandan.Controller;

import com.example.Vandan.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OrderController {

    @Autowired
    private JavaMailSender mailSender;

    @GetMapping("/order")
    public String showOrderForm(Model model) {
        model.addAttribute("order", new Order());
        return "order";
    }

    @PostMapping("/order")
    public String submitOrder(@ModelAttribute Order order, Model model) {
        // Calculate total price
        int pricePerUnit = order.getPackagingType().equals("tin") ? 3000 : 2850;
        int totalPrice = pricePerUnit * order.getQuantity();
        
        // Build email message
        StringBuilder emailBody = new StringBuilder();
        emailBody.append("=== NEW ORDER RECEIVED ===\n\n");
        emailBody.append("CUSTOMER DETAILS:\n");
        emailBody.append("Name: ").append(order.getName()).append("\n");
        emailBody.append("Contact: ").append(order.getContact()).append("\n");
        emailBody.append("Email: ").append(order.getEmail() != null ? order.getEmail() : "Not provided").append("\n\n");
        emailBody.append("DELIVERY ADDRESS:\n");
        emailBody.append(order.getAddress()).append("\n");
        emailBody.append("City: ").append(order.getCity()).append("\n");
        emailBody.append("Pincode: ").append(order.getPincode()).append("\n\n");
        emailBody.append("ORDER DETAILS:\n");
        emailBody.append("Product: Vandan Groundnut Oil - 15 Kg\n");
        emailBody.append("Packaging: ").append(order.getPackagingType().equals("tin") ? "Tin Container" : "Plastic Container").append("\n");
        emailBody.append("Quantity: ").append(order.getQuantity()).append(" unit(s)\n");
        emailBody.append("Price per unit: Rs. ").append(pricePerUnit).append("\n");
        emailBody.append("TOTAL: Rs. ").append(totalPrice).append("\n\n");
        if (order.getNotes() != null && !order.getNotes().isEmpty()) {
            emailBody.append("ADDITIONAL NOTES:\n").append(order.getNotes()).append("\n");
        }
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("jay60436@gmail.com");
        message.setSubject("New Order from " + order.getName() + " - " + order.getQuantity() + " x 15Kg");
        message.setText(emailBody.toString());
        mailSender.send(message);

        model.addAttribute("message", "Your order has been placed successfully! We will contact you shortly to confirm delivery details.");
        model.addAttribute("order", new Order());
        return "order";
    }
}
