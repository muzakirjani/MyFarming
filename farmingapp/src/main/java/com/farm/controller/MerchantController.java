package com.farm.controller;

import java.text.MessageFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.farm.api.controller.BaseController;
import com.farm.common.CommonUtil;
import com.farm.common.constants.URLContants;
import com.farm.mapper.service.MerchantMtbService;
import com.farm.mapper.vo.MerchantVO;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Hidden
@Slf4j
@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.APP_BASE_URL)
@Tag(name = "1. MerchantController", description = "Merchant Configuration APIs")
public class MerchantController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
		StringBuilder sb = new StringBuilder();
		for (String arr : args) {
			req.getSession().removeAttribute(arr);
			sb.append(arr).append(PIPE_SYMBOL);
		}
		log.debug("RESET SESSION: " + sb.toString());
		
		getCMSDomain(req);
	}

	@Autowired
	MerchantMtbService merchantMtbService;

	@Value("${farm.secret.key}")
	private String secretKey;

	@GetMapping(MERCHANTS)
	@Operation(summary = "Retrieve all Merchant List", description = "")
	public String findAll(HttpServletRequest req) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MerchantVO> list = null;
		try {
			baseData(req, new String[] { SESSION_BREAD_CRUMB, SESSION_BACK_ACTION, SESSION_MERCHANT_LIST, SESSION_MERCHANT_UID });
			list = merchantMtbService.findAll();
			log.info("LIST SIZE=> " + list.size());

			for (MerchantVO merchantVO : list) {
				String param0 = CommonUtil.getEncryptedData(merchantVO.getMerchantUid(), secretKey);
				String action = MessageFormat.format(merchantVO.getAction(), param0);
				merchantVO.setAction(action);
				//on hover image
				merchantVO.setLogoPath1(merchantVO.getLogoPath().replace(ZERO, ONE));
			}
			//get from merchant.jsp
			req.getSession().setAttribute(SESSION_MERCHANT_LIST, list);

		} catch (Exception e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}
		return PAGE_MERCHANT;
	}

}
