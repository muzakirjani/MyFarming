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
import com.farm.mapper.service.AnimalMtbService;
import com.farm.mapper.vo.AnimalVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.API_BASE_URL)
@Tag(name = "11. AnimalApiController", description = "Animal Configuration APIs")
public class AnimalApiController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	private Environment env;

	@Autowired
	AnimalMtbService service;

	@GetMapping(ANIMALS)
	@ResponseBody
	@Operation(summary = "Retrieve all Animal List", description = "")
	public List<AnimalVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<AnimalVO> list = null;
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

	@GetMapping(ANIMALS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Animal by AnimalUid", description = "")
	public AnimalVO findByUId(@PathVariable("uid") String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO vo = null;
		try {
			vo = service.findByUid(uid);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, uid, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@GetMapping(PATH_MERCHANT_UID + PATH_PACKAGE_UID + ANIMALS + ID)
	@ResponseBody
	@Operation(summary = "Retrieve a Animal by MerchantUid, PackageUid and AnimalId", description = "")
	public AnimalVO findByAnimalId(@PathVariable("merchant-uid") String merchantUid, @PathVariable("package-uid") String packageUid,
			@PathVariable("id") String animalId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO vo = null;
		try {
			vo = service.findByAnimalId(merchantUid, packageUid, animalId);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			String params = merchantUid + PIPE_SYMBOL + packageUid + PIPE_SYMBOL + animalId;
			printJson(methodName, methodName, params, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@GetMapping(PATH_MERCHANT_UID + PATH_PACKAGE_UID + ANIMALS + UID)
	@ResponseBody
	@Operation(summary = "Retrieve a Animal by MerchantUid, PackageUid and AnimalId", description = "")
	public AnimalVO findByAnimalUid(@PathVariable("merchant-uid") String merchantUid, @PathVariable("package-uid") String packageUid,
			@PathVariable("uid") String animalUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO vo = null;
		try {
			vo = service.findByAnimalUid(merchantUid, packageUid, animalUid);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			String params = merchantUid + PIPE_SYMBOL + packageUid + PIPE_SYMBOL + animalUid;
			printJson(methodName, methodName, params, vo);
			log.info(className + methodName + END);
		}
		return vo;
	}

	@PostMapping(ANIMALS)
	@ResponseBody
	@Operation(summary = "Add new Animal", description = "")
	public AnimalVO addAnimal(@RequestBody AnimalVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO res = null;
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

	@PutMapping(ANIMALS + UID)
	@ResponseBody
	@Operation(summary = "Update existing Animal by AnimalUid", description = "")
	public AnimalVO updateAnimal(@PathVariable("uid") String animalUid, @RequestBody AnimalVO req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO res = null;
		try {
			res = service.updateByUid(animalUid, req);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, res, res);
			log.info(className + methodName + END);
		}
		return res;
	}

	@DeleteMapping(ANIMALS + UID)
	@ResponseBody
	@Operation(summary = "Delete existing Sub-Menu by AnimalUid", description = "")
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

	@GetMapping(PATH_MERCHANT_UID + PATH_PACKAGE_UID + ANIMALS)
	@ResponseBody
	@Operation(summary = "Retrieve all Animal List by MerchantUid and PackageUid", description = "")
	public List<AnimalVO> findAllByMerchantUidAndPackageUid(@PathVariable("merchant-uid") String merchantUid,
			@PathVariable("package-uid") String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<AnimalVO> list = null;
		try {
			list = service.findAllByMerchantUidAndPackageUid(merchantUid, packageUid);
			log.info("LIST SIZE=> " + list.size());

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			String params = merchantUid + PIPE_SYMBOL + packageUid;
			printJson(methodName, methodName, params, list);
			log.info(className + methodName + END);
		}
		return list;
	}

}
