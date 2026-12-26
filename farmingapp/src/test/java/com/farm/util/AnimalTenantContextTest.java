package com.farm.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.server.ResponseStatusException;

import com.farm.common.CommonUtil;
import com.farm.common.constants.SessionContants;

class AnimalTenantContextTest implements SessionContants {

	@Test
	void requiresMerchantAndPackageSession() {
		MockHttpServletRequest request = new MockHttpServletRequest();

		ResponseStatusException exception = assertThrows(ResponseStatusException.class,
				() -> AnimalTenantContext.require(request, "test-key"));

		assertEquals(401, exception.getStatusCode().value());
	}

	@Test
	void rejectsRoutesOutsideTheSelectedTenant() {
		AnimalTenantContext tenant = new AnimalTenantContext("merchant-1", "package-1");

		ResponseStatusException exception = assertThrows(ResponseStatusException.class,
				() -> tenant.requireMatches("merchant-2", "package-1"));

		assertEquals(403, exception.getStatusCode().value());
	}

	@Test
	void decryptsTheSelectedMerchantAndPackageFromSession() {
		MockHttpServletRequest request = new MockHttpServletRequest();
		request.getSession().setAttribute(SESSION_MERCHANT_UID, CommonUtil.getEncryptedData("merchant-1", "test-key"));
		request.getSession().setAttribute(SESSION_PACKAGE_UID, CommonUtil.getEncryptedData("package-1", "test-key"));

		AnimalTenantContext tenant = AnimalTenantContext.require(request, "test-key");

		assertEquals(new AnimalTenantContext("merchant-1", "package-1"), tenant);
	}
}
