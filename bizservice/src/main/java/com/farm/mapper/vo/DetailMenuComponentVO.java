package com.farm.mapper.vo;

import java.io.Serializable;

import com.farm.factory.entity.DetailMenuComponentId;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetailMenuComponentVO implements Serializable {

	@JsonProperty("id")
	DetailMenuComponentId id;

	@JsonProperty("priority")
	private Integer priority;

	@JsonProperty("required")
	private Boolean required;

	@JsonProperty("disabled")
	private Boolean disabled;

}
