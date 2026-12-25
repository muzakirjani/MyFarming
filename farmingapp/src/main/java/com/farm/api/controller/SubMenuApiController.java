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
import com.farm.mapper.service.SubMenuMtbService;
import com.farm.mapper.vo.MerchantVO;
import com.farm.mapper.vo.SubMenuVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "4. SubMenuApiController", description = "Sub-Menu Configuration APIs")
public class SubMenuApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	private Environment env;

	@Autowired
	SubMenuMtbService service;

	@GetMapping(URLContants.SUB_MENUS)
	@ResponseBody
	@Operation(summary = "Retrieve all Sub-Menu List", description = "")
	public List<SubMenuVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubMenuVO> list = null;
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

	@GetMapping(SUB_MENUS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Sub-Menu by SubMenuUid", description = "")
	public SubMenuVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubMenuVO vo = null;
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
	
	@GetMapping(SUB_MENUS + UNIQUE + ID)
	@ResponseBody
	@Operation(summary = "Retrieve a SubMenu by SubMenuId", description = "")
	public SubMenuVO findBySubMenuId(@PathVariable("id") String subMenuId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubMenuVO vo = null;
		try {
			vo = service.findBySubMenuId(subMenuId);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, subMenuId, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(SUB_MENUS)
	@ResponseBody
	@Operation(summary = "Add new Sub-Menu", description = "")
	public SubMenuVO addSubMenu(@RequestBody SubMenuVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubMenuVO res = null;
		try {
			res = service.save(req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, res, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(SUB_MENUS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Sub-Menu by SubMenuUid", description = "")
	public SubMenuVO updateMenu(@PathVariable("uid") String subMenuUid, @RequestBody SubMenuVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubMenuVO res = null;
		try {
			res = service.updateByUid(subMenuUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, res, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(SUB_MENUS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Sub-Menu by SubMenuUid", description = "")
	public String deleteByUid(@PathVariable("uid") String subMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			service.deleteByUid(subMenuUid);
			response = env.getProperty(DELETE_SUCCESS);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, subMenuUid, response);
			log.info(className + methodName + END);
		}
		return response;

	}

	@GetMapping(PATH_MENU_UID + SUB_MENUS)
	@ResponseBody
	@Operation(summary = "Retrieve all Sub-Menu List by MenuUid", description = "")
	public List<SubMenuVO> findAllByMenuUid(@PathVariable("menu-uid") String menuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubMenuVO> list = null;
		try {
			list = service.findAllByMenuUid(menuUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, menuUid, list);
			log.info(className + methodName + END);
		}
		return list;
	}

}
