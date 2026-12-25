package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDate;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "animal_mtb")
public class AnimalMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "animal_uid", nullable = false, unique = true, length = 36)
	private String animalUid;

	@Column(name = "animal_id", nullable = false, length = 15)
	private String animalId;

	@Column(name = "batch_no")
	private String batchNo;

	@Column(name = "description", length = 75)
	private String description;

	@Column(name = "breed_type")
	private String breedType;

	@Column(name = "gender", length = 10)
	private String gender;

	@Column(name = "color")
	private String color;

	@Column(name = "parent_id")
	private String parentId;

	@Column(name = "blood_group")
	private String bloodGroup;

	@Column(name = "date_of_birth")
	private LocalDate dateOfBirth;

	@Column(name = "date_of_expiry")
	private LocalDate dateOfExpiry;

	@Column(name = "date_of_sale")
	private LocalDate dateOfSale;

	@Column(name = "sale_price")
	private Double salePrice;

	@Column(name = "last_weight")
	private Double lastWeight;

	@Column(name = "action")
	private String action;

	@Column(name = "logo_path")
	private String logoPath;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(name = "logo", columnDefinition = "MEDIUMTEXT")
	private String logo;

	@Column(name = "status")
	private Boolean status;

	@Column(name = "last_action")
	private String lastAction;

	@Column(name = "remarks", length = 100)
	private String remarks;

	@Column(name = "created_by", length = 55)
	private String createdBy;

	@CreatedDate
	@Column(name = "created_date")
	private Timestamp createdDate;

	@Column(name = "modified_by", length = 55)
	private String modifiedBy;

	@LastModifiedDate
	@Column(name = "modified_date")
	private Timestamp modifiedDate;

	@JsonIgnore
	@ManyToOne(cascade = { CascadeType.ALL  })
	@JoinColumn(name = "merchant_uid")
	private MerchantMtb merchantMtb;

	@JsonIgnore
	@ManyToOne(cascade = {  CascadeType.ALL  })
	@JoinColumn(name = "package_uid")
	private PackageMtb packageMtb;

}
