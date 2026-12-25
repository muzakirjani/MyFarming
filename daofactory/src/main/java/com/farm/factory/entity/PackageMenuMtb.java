package com.farm.factory.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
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
@Table(name = "package_menu_mtb")
public class PackageMenuMtb implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	PackageMenuId id;

	@Column(name = "priority")
	private Integer priority;

}
