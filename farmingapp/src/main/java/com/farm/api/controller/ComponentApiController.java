package com.farm.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.farm.common.constants.URLContants;
import com.farm.mapper.service.ComponentMtbService;
import com.farm.mapper.vo.ComponentVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "6. ComponentApiController", description = "Component Configuration APIs")
public class ComponentApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	ComponentMtbService service;

	@GetMapping(COMPONENTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Component List", description = "")
	public List<ComponentVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<ComponentVO> list = null;
		try {
			list = service.findAll();
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(COMPONENTS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Component by ComponentUid", description = "")
	public ComponentVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		ComponentVO vo = null;
		try {
			vo = service.findByUId(uid);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, uid, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(COMPONENTS)
	@ResponseBody
	@Operation(summary = "Add new Component", description = "")
	public ComponentVO addComponent(@RequestBody ComponentVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		ComponentVO res = null;
		try {
			res = service.save(req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(COMPONENTS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Component by ComponentUid", description = "")
	public ComponentVO updateComponent(@PathVariable("uid") String componentUid, @RequestBody ComponentVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		ComponentVO res = null;
		try {
			res = service.updateByUid(componentUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(COMPONENTS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Component by ComponentUid", description = "")
	public String deleteByUid(@PathVariable("uid") String componentUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			service.deleteByUid(componentUid);
			response = env.getProperty(DELETE_SUCCESS);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, componentUid, response);
			log.info(className + methodName + END);
		}
		return response;
	}

	@GetMapping(PATH_DETAIL_MENU_UID + COMPONENTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Component List by DetailMenuUid", description = "")
	public List<ComponentVO> findAllByDetailMenuUid(@PathVariable("detail-menu-uid") String detailMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<ComponentVO> list = null;
		try {
			list = service.findAllByDetailMenuUid(detailMenuUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, detailMenuUid, list);
			log.info(className + methodName + END);
		}
		return list;
	}
}
