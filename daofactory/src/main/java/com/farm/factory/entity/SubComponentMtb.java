package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
@Table(name = "sub_component_mtb")
public class SubComponentMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "sub_comp_uid", nullable = false, unique = true, length = 36)
	private String subCompUid;

	@Column(name = "sub_comp_id", nullable = true)
	private String subCompId;

	@Column(name = "sub_comp_name", nullable = false, length = 75)
	private String subCompName;
	
	@Column(name = "package_id", nullable = false, length = 15)
	private String packageId;

	@Column(name = "action_type")
	private String actionType;

	@Column(name = "action")
	private String action;

	@Column(name = "disabled")
	private Boolean disabled;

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

	@JsonIgnore
	@ManyToOne(cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	@JoinColumn(name = "comp_uid")
	private ComponentMtb componentMtb;

}
