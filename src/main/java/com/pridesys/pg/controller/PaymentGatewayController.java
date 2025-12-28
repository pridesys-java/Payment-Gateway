package com.pridesys.pg.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pridesys.pg.entity.SaPaymentGateway;
import com.pridesys.pg.service.PaymentGatewayService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ssl/payment")
public class PaymentGatewayController {

	private final PaymentGatewayService service;

	@GetMapping("/success")
	public String success(@RequestParam("val_id") String valId) {
		String status = service.validatePayment(valId);
		return "Payment status: " + status;
	}

	@GetMapping("/fail")
	public String fail(@RequestParam("tran_id") String tranId) {
		String status = service.saveFailStatus(tranId);
		return "Payment Failed";
	}

	@GetMapping("/cancel")
	public String cancel(@RequestParam("tran_id") String tranId) {
		String status = service.saveCancelStatus(tranId);
		return "Payment Cancelled";
	}

	@PostMapping("/ipn")
	public String ipn(@RequestParam Map<String, String> params) {

		String valId = params.get("val_id");
		if (valId == null)
			return "NO VAL_ID";

		String status = service.validatePayment(valId);

		return "IPN Received, status: " + status;
	}
	
	@GetMapping("/")
	public String home() {
		return "Success Pridesys Payment Gateway App!";
	}

}
