package com.pridesys.pg.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.pridesys.pg.entity.GgTemplorary;
import com.pridesys.pg.entity.SaPaymentGateway;
import com.pridesys.pg.repo.PgTempRepo;
import com.pridesys.pg.repo.SaPaymentGatewayRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentGatewayService {

	private final SaPaymentGatewayRepo repo;
	private final PgTempRepo tempRepo;
	
	@PersistenceContext
	private EntityManager em;

	private static String APP_SSL_STORE_ID = "pridesys0live";
	private static String APP_SSL_STORE_PASS = "6943DEA9D983690508";
	private static String APP_SSL_VALIDATION_URL = "https://sandbox.sslcommerz.com/validator/api/validationserverAPI.php";
	
	
	@Transactional
	public String validatePayment(String valId) {
		GgTemplorary temp = new GgTemplorary();
		temp.MIDDLEWARE_STATUS = "1=validatePayment! valId=" + valId;
		temp.SS_CREATED_ON = LocalDateTime.now().toString();

		temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
		tempRepo.save(temp);
		em.flush();

		String url = APP_SSL_VALIDATION_URL + "?val_id=" + valId + "&store_id=" + APP_SSL_STORE_ID + "&store_passwd="
				+ APP_SSL_STORE_PASS + "&format=json";

		RestTemplate restTemplate = new RestTemplate();
		Map<String, Object> result = restTemplate.getForObject(url, Map.class);

		if (result == null) {
			temp.MIDDLEWARE_STATUS = "2=validatePayment! valId=" + valId;
			temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
			tempRepo.save(temp);
			em.flush();
		}

		temp.MIDDLEWARE_STATUS = "3=validatePayment! valId=" + valId;
		temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
		tempRepo.save(temp);
		em.flush();

		String tranId = String.valueOf(result.get("tran_id"));
		String status = String.valueOf(result.get("status"));
		String bankTranId = String.valueOf(result.get("bank_tran_id"));
		String cardType = String.valueOf(result.get("card_type"));

		if (!"VALID".equalsIgnoreCase(status) && !"VALIDATED".equalsIgnoreCase(status)) {
			temp.MIDDLEWARE_STATUS = "4=validatePayment! status=" + status;
			temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
			tempRepo.save(temp);
			em.flush();
		}

		temp.MIDDLEWARE_STATUS = "5=validatePayment! status=" + status;
		temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
		tempRepo.save(temp);
		em.flush();

		Optional<SaPaymentGateway> opt = repo.getExistingPayment(tranId);

		if (opt.isPresent()) {
			SaPaymentGateway p = opt.get();

			temp.MIDDLEWARE_STATUS = "6=validatePayment! status=" + status;
			temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
			tempRepo.save(temp);
			em.flush();

			p.TRAN_ID = tranId;
			p.VAL_ID = valId;
			p.STATUS = status;
			p.BANK_TRAN_ID = bankTranId;
			p.CARD_TYPE = cardType;
			p.PAID_DATE = LocalDateTime.now();

			repo.save(p);
		} else {
			temp.MIDDLEWARE_STATUS = "7=validatePayment! status=" + status;
			temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
			tempRepo.save(temp);
			em.flush();
		}
		return "SUCCESS";
	}

	@Transactional
	public String saveFailStatus(String tranId) {
		GgTemplorary temp = new GgTemplorary();
		temp.MIDDLEWARE_STATUS = "Failed! tranId=" + tranId;
		temp.SS_CREATED_ON = LocalDateTime.now().toString();
		temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
		tempRepo.save(temp);

		SaPaymentGateway p = new SaPaymentGateway();
		Optional<SaPaymentGateway> existing = repo.getExistingPayment(tranId);

		if (existing.isPresent()) {
			p = existing.get();
			p.TRAN_ID = tranId;
			p.STATUS = "Payment Failed";
			p.SS_MODIFIED_ON = LocalDateTime.now().toString();

			repo.save(p);
		}

		return "Saved Payment Faild";
	}

	@Transactional
	public String saveCancelStatus(String tranId) {
		GgTemplorary temp = new GgTemplorary();
		temp.MIDDLEWARE_STATUS = "Canceled! tranId=" + tranId;
		temp.SS_CREATED_ON = LocalDateTime.now().toString();
		temp.GATEWAY_TEMPORARY_NO=tempRepo.getPk();
		tempRepo.save(temp);

		SaPaymentGateway p = new SaPaymentGateway();
		Optional<SaPaymentGateway> existing = repo.getExistingPayment(tranId);

		if (existing.isPresent()) {
			p = existing.get();
			p.TRAN_ID = tranId;
			p.STATUS = "Payment Canceled";
			p.SS_MODIFIED_ON = LocalDateTime.now().toString();

			repo.save(p);
		}

		return "Saved Payment Cancel";
	}

}
