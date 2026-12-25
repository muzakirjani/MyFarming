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
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.vo.PackageVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "2. PackageApiController", description = "Package Configuration APIs")
public class PackageApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	private Environment env;

	@Autowired
	PackageMtbService packageMtbService;

	@GetMapping(PACKAGES)
	@ResponseBody
	@Operation(summary = "Retrieve all Package List", description = "")
	public List<PackageVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<PackageVO> list = null;
		try {
			list = packageMtbService.findAll();
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return list;
	}

	@GetMapping(PACKAGES + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Package by PackageUid", description = "")
	public PackageVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = null;
		try {
			vo = packageMtbService.findByUId(uid);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, uid, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@GetMapping(PACKAGES + UNIQUE + ID)
	@ResponseBody
	@Operation(summary = "Retrieve a Package by PackageId", description = "")
	public PackageVO findByPackageId(@PathVariable("id") String packageId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = null;
		try {
			vo = packageMtbService.findByPackageId(packageId);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, packageId, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(PACKAGES)
	@ResponseBody
	@Operation(summary = "Add new Package", description = "")
	public PackageVO addPackage(@RequestBody PackageVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO res = null;
		try {
			res = packageMtbService.save(req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@PutMapping(PACKAGES + UID)
	@ResponseBody
	@Operation(summary = "Update existing Package by PackageUid", description = "")
	public PackageVO updatePackage(@PathVariable("uid") String packageUid, @RequestBody PackageVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO res = null;
		try {
			res = packageMtbService.updateByUid(packageUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, req, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(PACKAGES + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Package by PackageUid", description = "")
	public String deleteByUid(@PathVariable("uid") String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String response = null;
		try {
			packageMtbService.deleteByUid(packageUid);
			response = env.getProperty(DELETE_SUCCESS);
		} catch (Exception e) {
			log.error(methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, packageUid, response);
			log.info(className + methodName + END);
		}
		return response;
	}

	@GetMapping(PATH_MERCHANT_UID + PACKAGES)
	@ResponseBody
	@Operation(summary = "Retrieve all Package List by MerchantUid", description = "")
	public List<PackageVO> findAllByMerchantUid(@PathVariable("merchant-uid") String merchantUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<PackageVO> list = null;
		try {
			list = packageMtbService.findAllByMerchantUid(merchantUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, merchantUid, list);
			log.info(className + methodName + END);
		}
		return list;
	}

}
