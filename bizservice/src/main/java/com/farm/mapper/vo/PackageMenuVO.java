package com.farm.mapper.vo;

import java.io.Serializable;

import com.farm.factory.entity.PackageMenuId;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PackageMenuVO implements Serializable {

	@JsonProperty("id")
	PackageMenuId id;

	@JsonProperty("priority")
	private Integer priority;

}
