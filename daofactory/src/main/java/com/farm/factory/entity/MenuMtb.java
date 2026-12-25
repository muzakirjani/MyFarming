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
@Table(name = "menu_mtb")
public class MenuMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "menu_uid", nullable = false, unique = true, length = 36)
	private String menuUid;

	@Column(name = "menu_category")
	private String menuCategory;

	@Column(name = "menu_id", nullable = false, unique = true)
	private String menuId;

	@Column(name = "menu_name", nullable = false, unique = true, length = 75)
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

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "menuMtb", cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	private List<SubMenuMtb> subMenuMtbs;

	@JsonIgnore
	@ManyToMany(mappedBy = "menuMtbs", fetch = FetchType.LAZY, cascade = { CascadeType.ALL })
	private Set<PackageMtb> packageMtbs;

}
