package com.pridesys.pg.controller;

import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;
import com.pridesys.pg.entity.GgTemplorary;
import com.pridesys.pg.repo.PgTempRepo;
import com.pridesys.pg.service.PaymentGatewayService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ssl/payment")
public class PaymentGatewayController {

	private final PaymentGatewayService service;
	private final PgTempRepo tempRepo;
	private static String APP_REDIRECT_URL = "http://192.168.111.68:9999/pridebook/#/sl/forms/sl_1110";

	@PostMapping("/success")
	public RedirectView paymentSuccess(HttpServletRequest request) {
		String valId = request.getParameter("val_id");
		try {
			service.validatePayment(valId);
			return new RedirectView(APP_REDIRECT_URL);
		} catch (Exception e) {
			return new RedirectView(APP_REDIRECT_URL);
		}

	}

	@GetMapping("/fail")
	public RedirectView fail(HttpServletRequest request) {
		String tranId = request.getParameter("tran_id");
		service.saveFailStatus(tranId);
		return new RedirectView(APP_REDIRECT_URL);
	}

	@GetMapping("/cancel")
	public RedirectView cancel(HttpServletRequest request) {
		String tranId = request.getParameter("tran_id");
		service.saveCancelStatus(tranId);
		return new RedirectView(APP_REDIRECT_URL);
	}

	@PostMapping("/ipn")
	public String ipn(HttpServletRequest request) {
		String valId = request.getParameter("val_id");

		GgTemplorary temp = new GgTemplorary();
		temp.MIDDLEWARE_STATUS = "Controller ipn hits with tranId=";
		temp.SS_CREATED_ON = LocalDateTime.now().toString();
		tempRepo.save(temp);
		
		String status = service.validatePayment(valId);

		return "IPN Received, status: " + status;
	}

	@GetMapping("/")
	public String home() {
		return "Success Pridesys Payment Gateway App!";
	}

}
