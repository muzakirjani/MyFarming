package com.farm.mapper.vo;

import java.io.Serializable;
import java.sql.Timestamp;

import com.farm.common.constants.CommonContants;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerVO implements Serializable {

	@JsonProperty("banner_uid")
	private String bannerUid;

	@JsonProperty("banner_id")
	private String bannerId;

	@JsonProperty("description")
	private String description;

	@JsonProperty("banner_type")
	private String bannerType;
	
	@JsonProperty("device_type")
	private String deviceType;

	@JsonProperty("action_type")
	private String actionType;

	@JsonProperty("action")
	private String action;

	@JsonProperty("required")
	private Boolean required;

	@JsonProperty("logo_path")
	private String logoPath;

	@JsonProperty("logo")
	private String logo;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("from_date")
	private String fromDate;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("to_date")
	private String toDate;

	@JsonProperty("priority")
	private Integer priority;
	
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

}
