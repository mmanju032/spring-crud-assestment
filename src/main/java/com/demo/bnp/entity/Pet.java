package com.demo.bnp.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PET")
@Data
@NoArgsConstructor
public class Pet implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "PET_ID")
	private Long petId;
	

	private String petName;
	private int petAge;
	private String petType;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JsonIgnore
	private Owner owner;
	

}
