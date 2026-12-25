package com.farm.api.controller;

import java.util.ArrayList;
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
import com.farm.mapper.service.MerchantMtbService;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.vo.MerchantVO;
import com.farm.mapper.vo.PackageVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "1. MerchantApiController", description = "Merchant Configuration APIs")
public class MerchantApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	private Environment env;

	@Autowired
	MerchantMtbService merchantMtbService;

	@Autowired
	PackageMtbService packageMtbService;

	@GetMapping(MERCHANTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Merchant List", description = "")
	public List<MerchantVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MerchantVO> list = null;
		try {
			list = merchantMtbService.findAll();
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(MERCHANTS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Merchant by MerchantUid", description = "")
	public MerchantVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO vo = null;
		try {
			vo = merchantMtbService.findByUId(uid);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, uid, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@GetMapping(MERCHANTS + UNIQUE + ID)
	@ResponseBody
	@Operation(summary = "Retrieve a Merchant by MerchantId", description = "")
	public MerchantVO findByMerchantId(@PathVariable("id") String merchantId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO vo = null;
		try {
			vo = merchantMtbService.findByMerchantId(merchantId);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, merchantId, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(MERCHANTS)
	@ResponseBody
	@Operation(summary = "Add new Merchant", description = "")
	public MerchantVO addMerchant(@RequestBody MerchantVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO res = null;
		try {
			res = merchantMtbService.save(req);
			PackageVO vo = packageMtbService.findByPackageId("ADD_REMOVE");
			List<String> packages = new ArrayList<>();
			packages.add(vo.getPackageUid());
			merchantMtbService.updateMerchantAndPackageMapping(res.getMerchantUid(), packages);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(MERCHANTS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Merchant by MerchantUid", description = "")
	public MerchantVO updateMerchant(@PathVariable("uid") String merchantUid, @RequestBody MerchantVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO res = null;
		try {
			res = merchantMtbService.updateByUid(merchantUid, req);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(MERCHANTS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Merchant by MerchantUid", description = "")
	public String deleteByUid(@PathVariable("uid") String merchantUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			merchantMtbService.deleteByUid(merchantUid);
			response = env.getProperty(DELETE_SUCCESS);

		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, merchantUid, response);
			log.info(className + methodName + END);
		}
		return response;
	}

	@GetMapping(PATH_PACKAGE_UID + MERCHANTS)
	@ResponseBody
	@Operation(summary = "Retrieve all Merchant List by PackageUid", description = "")
	public List<MerchantVO> findAllByPackageUid(@PathVariable("package-uid") String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MerchantVO> list = null;
		try {
			list = merchantMtbService.findAllByPackageUid(packageUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, packageUid, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@PostMapping(MERCHANTS + MAPPING + PATH_MERCHANT_UID)
	@ResponseBody
	@Operation(summary = "Many-To-Many mapping between Merchant and Package", description = "")
	public MerchantVO updateMerchantAndPackageMapping(@PathVariable("merchant-uid") String merchantUid, @RequestBody List<String> packages) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO vo = null;
		try {
			vo = merchantMtbService.updateMerchantAndPackageMapping(merchantUid, packages);
			log.info("MERCHANT_UID=> " + merchantUid);
		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, packages, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}
}
