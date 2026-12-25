package com.farm.mapper.vo;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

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
public class FooterLinkVO implements Serializable {

	@JsonProperty("footer_link_uid")
	private String footerLinkUid;

	@JsonProperty("menu_id")
	private String menuId;

	@JsonProperty("menu_name")
	private String menuName;

	@JsonProperty("action_type")
	private String actionType;

	@JsonProperty("action")
	private String action;
	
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

	@JsonProperty("footer_link_vos")
	private List<FooterLinkVO> footerLinkVOs;
}
