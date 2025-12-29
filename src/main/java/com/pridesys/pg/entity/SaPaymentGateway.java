package com.pridesys.pg.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;

@Entity
@Table(name = "SA_PAYMENT_GATEWAY")
public class SaPaymentGateway {

	@Id
	@Column
	public Long PAYMENT_GATEWAY_NO;

	@Column
	public Long SOURCE_PK_NO;

	@Column
	public BigDecimal AMOUNT;

	@Column
	public String TRAN_ID;

	@Column
	public String BANK_TRAN_ID;

	@Column
	public String CURRENCY;

	@Column
	public String STATUS;

	@Column
	public String CARD_TYPE;

	@Column
	public String VAL_ID;

	@Column
	public LocalDateTime PAID_DATE;

	@JsonIgnore
	@Column(updatable = false)
	public Long SS_CREATOR;

	@JsonIgnore
	@Column(updatable = false)
	public String SS_CREATED_ON;

	@JsonIgnore
	@Column(insertable = false)
	public Long SS_MODIFIER;

	@JsonIgnore
	@Column(insertable = false)
	public String SS_MODIFIED_ON;

	@JsonIgnore
	@Column(updatable = false)
	public Long SS_OG_NO;

	@Column(updatable = false)
	public Long COMPANY_NO;

	@Column
	public String MIDDLEWARE_STATUS;
}
