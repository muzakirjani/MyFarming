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
public class AnimalVO implements Serializable {

	@JsonProperty("merchant_uid")
	private String merchantUid;

	@JsonProperty("package_uid")
	private String packageUid;

	@JsonProperty("animal_uid")
	private String animalUid;

	// @JsonFormat(pattern = CommonContants.ALPHANUMERIC_FORMAT)
	@JsonProperty("animal_id")
	private String animalId;

	@JsonProperty("batch_no")
	private String batchNo;

	@JsonProperty("description")
	private String description;

	@JsonProperty("breed_type")
	private String breedType;

	@JsonProperty("gender")
	private String gender;

	@JsonProperty("color")
	private String color;

	@JsonProperty("parent_id")
	private String parentId;

	@JsonProperty("blood_group")
	private String bloodGroup;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("date_of_birth")
	private String dateOfBirth;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("date_of_expiry")
	private String dateOfExpiry;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("date_of_sale")
	private String dateOfSale;

	@JsonProperty("sale_price")
	private Double salePrice;

	@JsonProperty("last_weight")
	private Double lastWeight;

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

	@JsonProperty("merchant_vo")
	private MerchantVO merchantVO;

	@JsonProperty("package_vo")
	private PackageVO packageVO;

	@JsonProperty("age")
	private String age;

	@JsonProperty("date_of")
	private String dateOf;

	@JsonProperty("filter_by")
	private String filterBy;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("from_date")
	private String fromDate;

	@JsonFormat(pattern = CommonContants.DATE_FORMAT_DD_MM_YYYY)
	@JsonProperty("to_date")
	private String toDate;
}
