package com.pridesys.pg.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "SA_PAYMENT_GATEWAY_TEMPORARY")
public class GgTemplorary {

	@Id
	@Column
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gg_temp_seq")
//	@SequenceGenerator(
//	    name = "gg_temp_seq",
//	    sequenceName = "S_SA_PAYMENT_GATEWAY_TEMPORARY",
//	    allocationSize = 1
//	)
	public Long GATEWAY_TEMPORARY_NO;

	@Column
	public String MIDDLEWARE_STATUS;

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

}
