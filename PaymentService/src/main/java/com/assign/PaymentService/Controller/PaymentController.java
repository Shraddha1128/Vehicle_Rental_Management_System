package com.assign.PaymentService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.assign.PaymentService.Entity.Payment;
import com.assign.PaymentService.Entity.Payment.PaymentStatus;
import com.assign.PaymentService.Service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	@Autowired
	private PaymentService paymentservice;
	
	@GetMapping
	public List<Payment> getAllPayments()
	{
		return paymentservice.getAllPayments();
	}
	
	@PostMapping
	public String createPayments(@RequestBody Payment payment)
	{
		paymentservice.createPayment(payment);
		return "Payment Created Successfully";
	}
	
	@GetMapping("/{paymentId}")
	public Payment getPaymentById(@PathVariable Long paymentId)
	{
		return paymentservice.getPaymentById(paymentId);
	}
	
	@GetMapping("/bookingId/{bookingId}")
	public List<Payment> getPaymentsByBookingId(@PathVariable Long bookingId) {
		return paymentservice.getPaymentsByBookingId(bookingId);
	}
	
	@GetMapping("/userId/{userId}")
	public List<Payment> getPaymentsByUserId(@PathVariable Long userId) {
		return paymentservice.getPaymentsByUserId(userId);
	
	}
	
	@PutMapping("/updatestatus")
	public Payment updatePaymentStatus(@RequestParam Long paymentId,@RequestParam PaymentStatus status) {
		return paymentservice.updatePaymentStatus(paymentId, status);
	}
	
	@GetMapping("/transactionId/{transactionId}")
	public Payment getPaymentByTransactionId(@PathVariable String transactionId) {
		return paymentservice.getPaymentByTransactionId(transactionId);
	}
	
	@PutMapping("/processpayment/{paymentId}")
	public Payment processPayment(@PathVariable Long paymentId) {
		return paymentservice.processPayment(paymentId);
	}
	
	@PutMapping("/refundpayment/{paymentId}")
	public Payment refundPayment(@PathVariable Long paymentId) {
		return paymentservice.refundPayment(paymentId);
	}
}
