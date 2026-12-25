package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDate;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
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
@Table(name = "banner_mtb")
public class BannerMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "banner_uid", nullable = false, unique = true, length = 36)
	private String bannerUid;

	@Column(name = "banner_id", nullable = false, unique = true)
	private String bannerId;

	@Column(name = "description", length = 75)
	private String description;

	@Column(name = "banner_type")
	private String bannerType;
	
	@Column(name = "device_type")
	private String deviceType;

	@Column(name = "action_type")
	private String actionType;

	@Column(name = "action")
	private String action;

	@Column(name = "required")
	private Boolean required;

	@Column(name = "logo_path")
	private String logoPath;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(name = "logo", columnDefinition = "MEDIUMTEXT")
	private String logo;

	@Column(name = "from_date")
	private LocalDate fromDate;

	@Column(name = "to_date")
	private LocalDate toDate;
	
	@Column(name = "priority")
	private Integer priority;

	@Column(name = "status")
	private Boolean status;

	@Column(name = "last_action")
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

}
