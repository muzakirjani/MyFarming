package com.farm.factory.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class PackageMenuId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "package_uid", nullable = false, unique = false, length = 36)
	private String packageUid;

	@Column(name = "menu_uid", nullable = false, unique = false, length = 36)
	private String menuUid;

}
