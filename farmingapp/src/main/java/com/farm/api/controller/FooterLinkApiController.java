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
import com.farm.mapper.service.FooterLinkMtbService;
import com.farm.mapper.vo.FooterLinkVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "11. FooterLinkApiController", description = "FooterLink Configuration APIs")
public class FooterLinkApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	Environment env;

	@Autowired
	FooterLinkMtbService service;

	@GetMapping(FOOTER_LINKS)
	@ResponseBody
	@Operation(summary = "Retrieve all FooterLink List", description = "")
	public List<FooterLinkVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<FooterLinkVO> list = null;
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


	@GetMapping(FOOTER_LINKS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a FooterLink by FooterLinkUid", description = "")
	public FooterLinkVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkVO vo = null;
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

	@GetMapping(FOOTER_LINKS + UNIQUE + ID)
	@ResponseBody
	@Operation(summary = "Retrieve a FooterLink by SubCompId", description = "")
	public FooterLinkVO findBySubCompId(@PathVariable("id") String subCompId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkVO vo = null;
		try {
			vo = service.findByMenuId(subCompId);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, subCompId, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(FOOTER_LINKS)
	@ResponseBody
	@Operation(summary = "Add new FooterLink", description = "")
	public FooterLinkVO addFooterLink(@RequestBody FooterLinkVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkVO res = null;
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

	@PutMapping(FOOTER_LINKS + UID)
	@ResponseBody
	@Operation(summary = "Update existing FooterLink by FooterLinkUid", description = "")
	public FooterLinkVO updateFooterLink(@PathVariable("uid") String componentUid, @RequestBody FooterLinkVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkVO res = null;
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

	@DeleteMapping(FOOTER_LINKS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing FooterLink by FooterLinkUid", description = "")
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
