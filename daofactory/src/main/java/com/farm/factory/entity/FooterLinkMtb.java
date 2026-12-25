package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "footer_link_mtb")
public class FooterLinkMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "footer_link_uid", nullable = false, unique = true, length = 36)
	private String footerLinkUid;

	@Column(name = "menu_id", nullable = false, unique = true)
	private String menuId;

	@Column(name = "menu_name")
	private String menuName;

	@Column(name = "action_type")
	private String actionType;

	@Column(name = "action")
	private String action;
	
	@Column(name = "priority")
	private Integer priority;
	
	@Column(name = "logo_path")
	private String logoPath;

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
