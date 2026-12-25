package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;
import java.util.Set;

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
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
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
@Table(name = "merchant_mtb")
public class MerchantMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "merchant_uid", nullable = false, unique = true, length = 36)
	private String merchantUid;

	@Column(name = "merchant_id", nullable = false, unique = true, length = 3)
	private String merchantId;

	@Column(name = "merchant_name", nullable = false, unique = true, length = 75)
	private String merchantName;

	@Column(name = "org_name")
	private String orgName;

	@Column(name = "language", nullable = false, length = 2)
	private String language;

	@Column(name = "date_format")
	private String dateFormat;

	@Column(name = "time_format")
	private String timeFormat;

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

	@Column(name = "theme_id", length = 36)
	private String themeId;
	
	@Column(name = "remarks")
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

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "merchantMtb", cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	private List<AnimalMtb> animalMtbs;

	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.ALL })
	@JoinTable(name = "merchant_package_mtb", joinColumns = @JoinColumn(name = "merchant_uid"), inverseJoinColumns = @JoinColumn(name = "package_uid"))
	private Set<PackageMtb> packageMtbs;

}
