package com.pridesys.pg.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.pridesys.pg.entity.SaPaymentGateway;

@Repository
public interface SaPaymentGatewayRepo extends JpaRepository<SaPaymentGateway, Long> {
	@Query(value = "SELECT * FROM SA_PAYMENT_GATEWAY WHERE TRAN_ID = :TRAN_ID", nativeQuery = true)
	public Optional<SaPaymentGateway> getExistingPayment(@Param("TRAN_ID") String tranId);

}
