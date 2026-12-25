package com.farm.mapper.vo;

import java.io.Serializable;
import java.sql.Timestamp;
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
public class MerchantVO  implements Serializable {

	@JsonProperty("merchant_uid")
	private String merchantUid;

	@JsonProperty("merchant_id")
	private String merchantId;

	@JsonProperty("merchant_name")
	private String merchantName;

	@JsonProperty("org_name")
	private String orgName;

	@JsonProperty("language")
	private String language;

	@JsonProperty("date_format")
	private String dateFormat;

	@JsonProperty("time_format")
	private String timeFormat;

	@JsonProperty("action")
	private String action;

	@JsonProperty("logo_path")
	private String logoPath;

	@JsonProperty("logo_path_1")
	private String logoPath1;

	@JsonProperty("logo")
	private String logo;

	@JsonProperty("status")
	private Boolean status;

	@JsonProperty("last_action")
	private String lastAction;
	
	@JsonProperty("theme_id")
	private String themeId;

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

	@JsonProperty("package_vos")
	private Set<PackageVO> packageVOs;

}
