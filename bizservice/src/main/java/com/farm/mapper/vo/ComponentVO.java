package com.farm.mapper.vo;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import com.farm.common.constants.CommonContants;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComponentVO implements Serializable {

	@JsonProperty("comp_uid")
	private String compUid;

	@JsonProperty("comp_id")
	private String compId;

	@JsonProperty("comp_name")
	private String compName;

	@JsonProperty("tool_tip")
	private String toolTip;

	@JsonProperty("comp_type")
	private String compType;

	@JsonProperty("action_type")
	private String actionType;

	@JsonProperty("action")
	private String action;

	@JsonProperty("required")
	private Boolean required;

	@JsonProperty("disabled")
	private Boolean disabled;

	@JsonProperty("priority")
	private Integer priority;

	@JsonProperty("logo_path")
	private String logoPath;

	@JsonProperty("value")
	private String value;

	@JsonProperty("regex")
	private String regex;

	@JsonProperty("hint")
	private String hint;

	@JsonProperty("place_holder")
	private String placeHolder;

	@JsonProperty("minlength")
	private String minlength;

	@JsonProperty("maxlength")
	private String maxlength;

	@JsonProperty("status")
	private Boolean status;

	@JsonProperty("last_action")
	private String lastAction;

	@JsonProperty("remarks")
	private String remarks;

	@JsonProperty("created_by")
	private String createdBy;

	@JsonFormat(pattern = CommonContants.DATE_TIME_FORMAT, timezone = CommonContants.GMT_TIME_ZONE)
	@JsonProperty("created_date")
	private Timestamp createdDate;

	@JsonProperty("modified_by")
	private String modifiedBy;

	@JsonFormat(pattern = CommonContants.DATE_TIME_FORMAT, timezone = CommonContants.GMT_TIME_ZONE)
	@JsonProperty("modified_date")
	private Timestamp modifiedDate;

	@JsonProperty("sub_component_vos")
	private List<SubComponentVO> subComponentVOs = new ArrayList<>();

	@JsonProperty("detail_menu_vos")
	private Set<DetailMenuVO> detailMenuVOs = new LinkedHashSet<>();

}
