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
public class DetailMenuComponentId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "detail_menu_uid", nullable = false, unique = false, length = 36)
	private String detailMenuUid;

	@Column(name = "comp_uid", nullable = false, unique = false, length = 36)
	private String compUid;

}
