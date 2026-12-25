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
@Table(name = "package_mtb")
public class PackageMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "package_uid", nullable = false, unique = true, length = 36)
	private String packageUid;

	@Column(name = "package_id", nullable = false, unique = true, length = 15)
	private String packageId;

	@Column(name = "package_name", nullable = false, unique = true, length = 75)
	private String packageName;

	@Column(name = "package_desc")
	private String packageDesc;

	@Column(name = "action")
	private String action;

	@Column(name = "priority")
	private Integer priority;

	@Column(name = "logo_path")
	private String logoPath;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(name = "logo", columnDefinition = "MEDIUMTEXT")
	private String logo;

	@Column(name = "status")
	private Boolean status;

	@Column(name = "last_action", nullable = false, length = 1)
	private String lastAction;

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

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "packageMtb", cascade = {  CascadeType.ALL })
	private List<AnimalMtb> animalMtbs;

	@JsonIgnore
	@ManyToMany(mappedBy = "packageMtbs", fetch = FetchType.LAZY, cascade = { CascadeType.ALL })
	private Set<MerchantMtb> merchantMtbs;

	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.ALL })
	@JoinTable(name = "package_menu_mtb", joinColumns = @JoinColumn(name = "package_uid"), inverseJoinColumns = @JoinColumn(name = "menu_uid"))
	private Set<MenuMtb> menuMtbs;

}
