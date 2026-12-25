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
import com.farm.mapper.service.BannerMtbService;
import com.farm.mapper.vo.BannerVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "10. BannerApiController", description = "Banner Configuration APIs")
public class BannerApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	BannerMtbService service;

	@GetMapping(BANNERS)
	@ResponseBody
	@Operation(summary = "Retrieve all Banner List", description = "")
	public List<BannerVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<BannerVO> list = null;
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

	@GetMapping(TYPE + BANNERS + PATH_TYPE)
	@ResponseBody
	@Operation(summary = "Retrieve all Banner List", description = "")
	public List<BannerVO> findAll(@PathVariable("type") String type) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<BannerVO> list = null;
		try {
			list = service.findAllByBannerType(type);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(BANNERS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Banner by BannerUid", description = "")
	public BannerVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerVO vo = null;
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

	@GetMapping(BANNERS + UNIQUE + ID)
	@ResponseBody
	@Operation(summary = "Retrieve a Banner by BannerId", description = "")
	public BannerVO findByBannerId(@PathVariable("id") String bannerId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerVO vo = null;
		try {
			vo = service.findByBannerId(bannerId);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, bannerId, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(BANNERS)
	@ResponseBody
	@Operation(summary = "Add new Banner", description = "")
	public BannerVO addBanner(@RequestBody BannerVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerVO res = null;
		try {
			res = service.save(req);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(BANNERS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Banner by BannerUid", description = "")
	public BannerVO updateBanner(@PathVariable("uid") String componentUid, @RequestBody BannerVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerVO res = null;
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

	@DeleteMapping(BANNERS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Banner by BannerUid", description = "")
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

}
