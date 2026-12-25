package com.farm.api.controller;

import java.util.List;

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
import com.farm.mapper.service.DetailMenuComponentMtbService;
import com.farm.mapper.vo.DetailMenuComponentVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "9. DetailMenuComponentApiController", description = "Detail-Menu And Component Configuration APIs")
public class DetailMenuComponentApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	DetailMenuComponentMtbService service;

	@PostMapping(DETAIL_MENUS + MAPPING + PATH_DETAIL_MENU_UID)
	@ResponseBody
	@Operation(summary = "Many-To-Many mapping between Detail-Menu and Component", description = "")
	public String updateDetailMenuAndComponentMapping(@PathVariable("detail-menu-uid") String detailMenuUid,
			@RequestBody List<DetailMenuComponentVO> vos) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			service.updateDetailMenuAndComponentMapping(detailMenuUid, vos);
			response = env.getProperty(UPDATE_SUCCESS);
			log.info("DETAIL_MENU_UID=> " + detailMenuUid);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, vos, response);
			log.info(className + methodName + END);
		}
		return response;
	}
}
