package com.farm.factory.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "sub_menu_mtb")
public class SubMenuMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "sub_menu_uid", nullable = false, unique = true, length = 36)
	private String subMenuUid;

	@Column(name = "sub_menu_id", nullable = false, unique = true)
	private String subMenuId;

	@Column(name = "sub_menu_name", nullable = false, length = 75)
	private String subMenuName;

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

	@JsonIgnore
	@ManyToOne(cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	@JoinColumn(name = "menu_uid")
	private MenuMtb menuMtb;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "subMenuMtb", cascade = { CascadeType.MERGE, CascadeType.PERSIST })
	private List<DetailMenuMtb> detailMenuMtbs;
}
