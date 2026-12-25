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
import com.farm.mapper.service.DetailMenuMtbService;
import com.farm.mapper.vo.DetailMenuVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "5. DetailMenuApiController", description = "Detail-Menu Configuration APIs")
public class DetailMenuApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	DetailMenuMtbService service;

	@GetMapping(DETAIL_MENUS)
	@ResponseBody
	@Operation(summary = "Retrieve all Detail-Menu List", description = "")
	public List<DetailMenuVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<DetailMenuVO> list = null;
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

	@GetMapping(DETAIL_MENUS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Detail-Menu by DetailMenuUid", description = "")
	public DetailMenuVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuVO vo = null;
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

	@PostMapping(DETAIL_MENUS)
	@ResponseBody
	@Operation(summary = "Add new Detail-Menu", description = "")
	public DetailMenuVO addMenu(@RequestBody DetailMenuVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuVO res = null;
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

	@PutMapping(DETAIL_MENUS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Detail-Menu by DetailMenuUid", description = "")
	public DetailMenuVO updateMenu(@PathVariable("uid") String detailMenuUid, @RequestBody DetailMenuVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuVO res = null;
		try {
			res = service.updateByUid(detailMenuUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(DETAIL_MENUS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Detail-Menu by DetailMenuUid", description = "")
	public String deleteByUid(@PathVariable("uid") String detailMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			service.deleteByUid(detailMenuUid);
			response = env.getProperty(DELETE_SUCCESS);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, detailMenuUid, response);
			log.info(className + methodName + END);
		}
		return response;
	}

	@GetMapping(PATH_SUB_MENU_UID + DETAIL_MENUS)
	@ResponseBody
	@Operation(summary = "Retrieve all Detail-Menu List by SubMenuUid", description = "")
	public List<DetailMenuVO> findAllBySubMenuUid(@PathVariable("sub-menu-uid") String subMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<DetailMenuVO> list = null;
		try {
			list = service.findAllBySubMenuUid(subMenuUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, subMenuUid, list);
			log.info(className + methodName + END);
		}
		return list;
	}

}
