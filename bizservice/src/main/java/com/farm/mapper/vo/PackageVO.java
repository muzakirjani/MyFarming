package com.farm.mapper.vo;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.HashSet;
import java.util.LinkedHashSet;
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
public class PackageVO  implements Serializable {

	@JsonProperty("package_uid")
	private String packageUid;

	@JsonProperty("package_id")
	private String packageId;

	@JsonProperty("package_name")
	private String packageName;

	@JsonProperty("package_desc")
	private String packageDesc;

	@JsonProperty("action")
	private String action;

	@JsonProperty("priority")
	private Integer priority;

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

	@JsonProperty("merchant_vos")
	private Set<MerchantVO> merchantVOs = new HashSet<>();

	@JsonProperty("menu_vos")
	private Set<MenuVO> menuVOs = new LinkedHashSet<>();
}
