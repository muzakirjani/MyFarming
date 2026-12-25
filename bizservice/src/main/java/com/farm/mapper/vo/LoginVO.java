package com.farm.mapper.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginVO  implements Serializable {

	@JsonProperty("merchant_id")
	private String merchantId;

	@JsonProperty("user_name")
	private String userName;

	@JsonProperty("user_pwd")
	private String userPassword;

}
