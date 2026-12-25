package com.farm.mapper.vo;

import java.io.Serializable;
import java.sql.Timestamp;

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
public class SubComponentVO implements Serializable {

	@JsonProperty("comp_uid")
	private String compUid;

	@JsonProperty("sub_comp_uid")
	private String subCompUid;

	@JsonProperty("sub_comp_id")
	private String subCompId;

	@JsonProperty("sub_comp_name")
	private String subCompName;
	
	@JsonProperty("package_id")
	private String packageId;

	@JsonProperty("action_type")
	private String actionType;

	@JsonProperty("action")
	private String action;

	@JsonProperty("disabled")
	private Boolean disabled;

	@JsonProperty("priority")
	private Integer priority;

	@JsonProperty("logo_path")
	private String logoPath;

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

	@JsonProperty("component_vo")
	private MenuVO componentVO;

}
