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
import com.farm.mapper.service.SubComponentMtbService;
import com.farm.mapper.vo.SubComponentVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "7. SubComponentApiController", description = "Sub-Component Configuration APIs")
public class SubComponentApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	SubComponentMtbService subComponentMtbService;

	@GetMapping(SUB_COMPONENTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Sub-Component List", description = "")
	public List<SubComponentVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> list = null;
		try {
			list = subComponentMtbService.findAll();
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(SUB_COMPONENTS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Sub-Component by SubComponentUid", description = "")
	public SubComponentVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubComponentVO vo = null;
		try {
			vo = subComponentMtbService.findByUId(uid);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, uid, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(SUB_COMPONENTS)
	@ResponseBody
	@Operation(summary = "Add new Sub-Component", description = "")
	public SubComponentVO addSubComponent(@RequestBody SubComponentVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubComponentVO res = null;
		try {
			res = subComponentMtbService.save(req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(SUB_COMPONENTS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Sub-Component by SubComponentUid", description = "")
	public SubComponentVO updateSubComponent(@PathVariable("uid") String subComponentUid, @RequestBody SubComponentVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubComponentVO res = null;
		try {
			res = subComponentMtbService.updateByUid(subComponentUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(SUB_COMPONENTS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Sub-Component by SubComponentUid", description = "")
	public String deleteByUid(@PathVariable("uid") String subComponentUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			subComponentMtbService.deleteByUid(subComponentUid);
			response = env.getProperty(DELETE_SUCCESS);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, subComponentUid, response);
			log.info(className + methodName + END);
		}
		return response;
	}

	@GetMapping(PATH_COMPONENT_UID + SUB_COMPONENTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Sub-Component List by ComponentUid", description = "")
	public List<SubComponentVO> findAllByComponentUid(@PathVariable("component-uid") String componentUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> list = null;
		try {
			list = subComponentMtbService.findAllByComponentUid(componentUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(UNIQUE + ID + SUB_COMPONENTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Sub-Component List by ComponentId", description = "")
	public List<SubComponentVO> findAllByComponentId(@PathVariable("id") String componentId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> list = null;
		try {
			list = subComponentMtbService.findAllByComponentId(componentId);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}
}
