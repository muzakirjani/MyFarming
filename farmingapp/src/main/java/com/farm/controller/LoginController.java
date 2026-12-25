package com.farm.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.farm.api.controller.BaseController;
import com.farm.common.CommonUtil;
import com.farm.common.constants.URLContants;
import com.farm.mapper.service.BannerMtbService;
import com.farm.mapper.service.MerchantMtbService;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.vo.LoginVO;
import com.farm.mapper.vo.MerchantVO;
import com.farm.mapper.vo.PackageVO;
import com.farm.util.ComponentUtil;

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
@Tag(name = "1. LoginController", description = "Login Configuration APIs")
public class LoginController extends BaseController {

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

	@Autowired
	PackageMtbService packageMtbService;

	@Autowired
	BannerMtbService bannerMtbService;

	@Value("${farm.secret.key}")
	private String secretKey;

	@GetMapping(value = URLContants.LOGIN)
	public String login(HttpServletRequest req) throws IOException {
		System.out.println("testConnection called.");
		System.out.println("User-Agent: " + req.getHeader("user-agent"));
		System.out.println("getRemoteAddr: " + req.getRemoteAddr());
		return PAGE_LOGIN;
	}

	@PostMapping(path = VALIDATE_LOGIN, consumes = "application/x-www-form-urlencoded")
	@Operation(summary = "Validate Login", description = "")
	public String validateLogin(HttpServletRequest req, LoginVO loginVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String forwardJsp = PAGE_LOGIN;
		String merchantId = EMPTY;
		List<PackageVO> list = null;
		ComponentUtil compUtil = new ComponentUtil();
		try {
			baseData(req, new String[] { SESSION_BREAD_CRUMB, SESSION_BACK_ACTION, SESSION_PACKAGE_LIST,
					SESSION_PACKAGE_UID, SESSION_MENU_LIST, SESSION_MENU_UID });

			merchantId = loginVO.getMerchantId();

			// Bread Crumb
			MerchantVO merchantVO = merchantMtbService.findByMerchantId(merchantId);

			if (merchantVO != null) {

				String breadcrumb = compUtil.getbreadcrumbComponent(merchantVO.getOrgName(), null, null);
				req.getSession().setAttribute(SESSION_BREAD_CRUMB, breadcrumb);

				// Banner Generation
				loadBanners(req, bannerMtbService, MERCHANT, SESSION_MERCHANT_BANNERS);

				list = packageMtbService.findAllByMerchantUid(merchantVO.getMerchantUid());
				log.info("LIST SIZE=> " + list.size());

				for (PackageVO packageVO : list) {

					String param0 = CommonUtil.getEncryptedData(packageVO.getPackageUid(), secretKey);

					String action = MessageFormat.format(packageVO.getAction(), param0);
					packageVO.setAction(action);
					packageVO.setLogoPath1(packageVO.getLogoPath().replace(ZERO, ONE));
					
					if(packageVO.getPackageId().equals("SERVICES")) {
						loadServices(req, packageMtbService, packageVO.getPackageUid(), SESSION_SERVICES_MAP);
					}
				}

				String merchantUidEnc = CommonUtil.getEncryptedData(merchantVO.getMerchantUid(), secretKey);
				req.getSession().setAttribute(SESSION_MERCHANT_UID, merchantUidEnc);
				req.getSession().setAttribute(SESSION_PACKAGE_LIST, list);
				
				forwardJsp = PAGE_PACKAGE;
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, merchantId, list);
			log.info(className + methodName + END);
		}
		return forwardJsp;
	}

}
