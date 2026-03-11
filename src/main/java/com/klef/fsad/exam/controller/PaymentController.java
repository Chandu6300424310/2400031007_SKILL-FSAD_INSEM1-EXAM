package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService paymentService;

    @PostMapping("/add")
    public String addPayment(@RequestBody Payment payment) {
         paymentService.addPayment(payment);
        return "success";
    }

    @GetMapping("/all")
    public List<Payment> getPayments() {
        return paymentService.getAllPayments();
    }
}