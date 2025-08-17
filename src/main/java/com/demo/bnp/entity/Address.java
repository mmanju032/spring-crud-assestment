package com.demo.bnp.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ADDRESS")
@Data
@NoArgsConstructor
public class Address implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "ADDRESS_ID")
	private Long addressId;

	private String city;
	private String type;
	private String addressName;
	private String number;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	private Owner owner;

}
