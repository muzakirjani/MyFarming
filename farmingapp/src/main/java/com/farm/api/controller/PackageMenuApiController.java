package com.farm.api.controller;

import java.util.LinkedHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.farm.common.constants.URLContants;
import com.farm.mapper.service.PackageMenuMtbService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "8. PackageMenuApiController", description = "Package And Menu Configuration APIs")
public class PackageMenuApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	PackageMenuMtbService service;

	@PostMapping(PACKAGES + MAPPING + PATH_PACKAGE_UID)
	@ResponseBody
	@Operation(summary = "Many-To-Many mapping between Package and Menu", description = "")
	public String updatePackageAndMenuMapping(@PathVariable("package-uid") String packageUid, @RequestBody LinkedHashMap<String, Integer> menus) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			service.updatePackageAndMenuMapping(packageUid, menus);
			response = env.getProperty(UPDATE_SUCCESS);
			log.info("PACKAGE_UID=> " + packageUid);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, menus, response);
			log.info(className + methodName + END);
		}
		return response;
	}

}
