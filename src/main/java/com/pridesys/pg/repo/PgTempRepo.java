package com.pridesys.pg.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.pridesys.pg.entity.GgTemplorary;

@Repository
public interface PgTempRepo extends JpaRepository<GgTemplorary, Long> {

	@Query(value = "SELECT S_SA_PAYMENT_GATEWAY_TEMPORARY.NEXTVAL FROM DUAL", nativeQuery = true)
	public Long getPk();
}
