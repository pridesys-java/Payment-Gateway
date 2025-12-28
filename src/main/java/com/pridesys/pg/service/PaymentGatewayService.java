package com.pridesys.pg.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.pridesys.pg.entity.SaPaymentGateway;
import com.pridesys.pg.repo.SaPaymentGatewayRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentGatewayService {

	private final SaPaymentGatewayRepo repo;

	private static String APP_SSL_STORE_ID = "pridesys0live";
	private static String APP_SSL_STORE_PASS = "6943DEA9D983690508";
	private static String APP_SSL_VALIDATION_URL = "https://sandbox.sslcommerz.com/validator/api/validationserverAPI.php";

	public String validatePayment(String valId) {
		SaPaymentGateway p;
		String url = APP_SSL_VALIDATION_URL + "?val_id=" + valId + "&store_id=" + APP_SSL_STORE_ID + "&store_passwd="
				+ APP_SSL_STORE_PASS + "&format=json";

		RestTemplate restTemplate = new RestTemplate();
		Map<String, Object> result = restTemplate.getForObject(url, Map.class);

		if (result == null) {
			return null;
		}

		Object tId = result.get("tran_id");
		Object stus = result.get("status");
		Object bTranId = result.get("bank_tran_id");
		Object cType = result.get("card_type");
		Object amtObj = result.get("amount");

		String tranId = null;
		String status = null;
		String bankTranId = null;
		String cardType = null;
		BigDecimal amount = null;

		if (tId != null) {
			tranId = String.valueOf(tId);
		}
		if (stus != null) {
			status = String.valueOf(stus);
		}
		if (bTranId != null) {
			bankTranId = String.valueOf(bTranId);
		}
		if (cType != null) {
			cardType = String.valueOf(cType);
		}
		if (amtObj != null) {
			amount = (BigDecimal) amtObj;
		}

		Optional<SaPaymentGateway> existing = repo.getExistingPayment(tranId);

		if (existing.isPresent()) {
			p = existing.get();
			p.VAL_ID = valId;
			p.TRAN_ID = tranId;
			p.AMOUNT = amount;
			p.STATUS = status;
			p.BANK_TRAN_ID = bankTranId;
			p.CARD_TYPE = cardType;
			p.SS_MODIFIED_ON = LocalDateTime.now().toString();
			p.PAID_DATE = LocalDateTime.now();

			repo.save(p);
		}
		return "success";
	}

	public String saveFailStatus(String tranId) {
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

	public String saveCancelStatus(String tranId) {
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
