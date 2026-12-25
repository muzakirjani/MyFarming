package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;
import java.util.Set;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "component_mtb")
public class ComponentMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "comp_uid", nullable = false, unique = true, length = 36)
	private String compUid;

	@Column(name = "comp_id", nullable = false)
	private String compId;

	@Column(name = "comp_name", nullable = true, length = 500)
	private String compName;

	@Column(name = "tool_tip")
	private String toolTip;

	@Column(name = "comp_type")
	private String compType;

	@Column(name = "action_type")
	private String actionType;

	@Column(name = "action")
	private String action;

	@Column(name = "required")
	private Boolean required;

	@Column(name = "disabled")
	private Boolean disabled;

	@Column(name = "priority")
	private Integer priority;

	@Column(name = "logo_path")
	private String logoPath;

	@Column(name = "regex")
	private String regex;

	@Column(name = "hint")
	private String hint;

	@Column(name = "place_holder")
	private String placeHolder;

	@Column(name = "minlength")
	private String minlength;

	@Column(name = "maxlength")
	private String maxlength;

	@Column(name = "value")
	private String value;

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

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "componentMtb", cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	private List<SubComponentMtb> subComponentMtbs;

	@JsonIgnore
	@ManyToMany(mappedBy = "componentMtbs", fetch = FetchType.LAZY)
	private Set<DetailMenuMtb> detailMenuMtbs;

}
