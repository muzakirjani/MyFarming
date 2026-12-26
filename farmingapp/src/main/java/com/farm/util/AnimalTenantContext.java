package com.farm.util;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.farm.common.CommonUtil;
import com.farm.common.constants.CommonContants;
import com.farm.common.constants.SessionContants;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public record AnimalTenantContext(String merchantUid, String packageUid) implements SessionContants {

	public static AnimalTenantContext require(HttpServletRequest request, String secretKey) {
		HttpSession session = request.getSession(false);
		if (session == null) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Select a merchant and package first.");
		}

		Object merchantValue = session.getAttribute(SESSION_MERCHANT_UID);
		Object packageValue = session.getAttribute(SESSION_PACKAGE_UID);
		if (!(merchantValue instanceof String merchantUid) || merchantUid.isBlank()
				|| !(packageValue instanceof String packageUid) || packageUid.isBlank()) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Select a merchant and package first.");
		}

		try {
			Map<String, String> merchant = CommonUtil.getDecryptedData(merchantUid, secretKey);
			Map<String, String> packageData = CommonUtil.getDecryptedData(packageUid, secretKey);
			String decryptedMerchantUid = merchant.get(CommonContants.VAL1);
			String decryptedPackageUid = packageData.get(CommonContants.VAL1);
			if (decryptedMerchantUid == null || decryptedMerchantUid.isBlank()
					|| decryptedPackageUid == null || decryptedPackageUid.isBlank()) {
				throw new IllegalArgumentException("Empty tenant identifier.");
			}
			return new AnimalTenantContext(decryptedMerchantUid, decryptedPackageUid);
		} catch (RuntimeException exception) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "The selected merchant or package is invalid.",
					exception);
		}
	}

	public void requireMatches(String requestedMerchantUid, String requestedPackageUid) {
		if (!merchantUid.equals(requestedMerchantUid) || !packageUid.equals(requestedPackageUid)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN,
					"The request is outside the selected merchant and package.");
		}
	}
}
