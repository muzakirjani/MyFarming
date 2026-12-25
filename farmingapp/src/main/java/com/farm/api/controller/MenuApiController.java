package com.farm.api.controller;

import java.util.List;
import java.util.Set;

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
import com.farm.mapper.service.MenuMtbService;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.service.SubMenuMtbService;
import com.farm.mapper.vo.MenuVO;
import com.farm.mapper.vo.PackageVO;
import com.farm.mapper.vo.SubMenuVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "3. MenuApiController", description = "Menu Configuration APIs")
public class MenuApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	private Environment env;

	@Autowired
	PackageMtbService packageMtbService;

	@Autowired
	MenuMtbService menuMtbService;

	@Autowired
	SubMenuMtbService subMenuMtbService;

	@GetMapping(MENUS)
	@ResponseBody
	@Operation(summary = "Retrieve all Menu List", description = "")
	public List<MenuVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MenuVO> list = null;
		try {
			list = menuMtbService.findAll();
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(MENUS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Menu by MenuUid", description = "")
	public MenuVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MenuVO vo = null;
		try {
			vo = menuMtbService.findByUId(uid);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, uid, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(MENUS)
	@ResponseBody
	@Operation(summary = "Add new Menu", description = "")
	public MenuVO addMenu(@RequestBody MenuVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);
		MenuVO res = null;
		try {
			res = menuMtbService.save(req);
		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(MENUS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Menu by MenuUid", description = "")
	public MenuVO updateMenu(@PathVariable("uid") String menuUid, @RequestBody MenuVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MenuVO res = null;
		try {
			res = menuMtbService.updateByUid(menuUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(MENUS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Menu by MenuUid", description = "")
	public String deleteByUid(@PathVariable("uid") String menuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			menuMtbService.deleteByUid(menuUid);
			response = env.getProperty(DELETE_SUCCESS);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, menuUid, response);
			log.info(className + methodName + END);
		}
		return response;
	}

	@GetMapping(PATH_PACKAGE_UID + MENUS)
	@ResponseBody
	@Operation(summary = "Retrieve all Menu List by PackageUid", description = "")
	public Set<MenuVO> findAllByPackageUid(@PathVariable("package-uid") String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = null;
		try {
			vo = packageMtbService.findByUId(packageUid);
			for (MenuVO menuVO : vo.getMenuVOs()) {
				List<SubMenuVO> subMenuVOs = subMenuMtbService.findAllByMenuUid(menuVO.getMenuUid());
				menuVO.getSubMenuVOs().addAll(subMenuVOs);
			}

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, packageUid, vo);
			log.info(className + methodName + END);
		}
		return vo.getMenuVOs();
	}
}
