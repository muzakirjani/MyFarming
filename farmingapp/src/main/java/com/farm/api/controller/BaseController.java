package com.farm.api.controller;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.farm.common.CommonUtil;
import com.farm.common.constants.CommonContants;
import com.farm.common.constants.SessionContants;
import com.farm.common.constants.URLContants;
import com.farm.mapper.service.BannerMtbService;
import com.farm.mapper.service.FooterLinkMtbService;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.vo.BannerVO;
import com.farm.mapper.vo.FooterLinkVO;
import com.farm.mapper.vo.MenuVO;
import com.farm.mapper.vo.PackageVO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class BaseController extends CommonUtil implements URLContants, SessionContants {

	@Autowired
	ObjectMapper mapper;

	@Autowired
	HttpServletRequest request;
	
	@Autowired
	FooterLinkMtbService footerLinkMtbService;

	@Value("${farm.secret.key}")
	private String secretKey;

	@Value("${farm.cms.enabled}")
	private String cmsEnabled;

	@Value("${farm.cms.domain}")
	private String cmsDomain;

	public abstract void baseData(HttpServletRequest req, String[] args);

	private String getContextPath(HttpServletRequest req) throws MalformedURLException {
		URL url = URI.create(req.getRequestURL().toString()).toURL();
		String contextPath = url.getProtocol() + "://" + url.getAuthority() + req.getContextPath();
		// System.out.println(req.getContextPath());
		// System.out.println(contextPath);
		return contextPath;
	}

	public String getCMSDomain(HttpServletRequest req) {

		String domain = (String) req.getSession().getAttribute(SESSION_CMS_DOMAIN);

		if (domain == null) {
			try {
				boolean enabled = StringUtils.isNotBlank(cmsEnabled) && "Y".equals(cmsEnabled) ? Boolean.TRUE
						: Boolean.FALSE;
				domain = enabled && StringUtils.isNotBlank(cmsDomain) ? cmsDomain : getContextPath(req);
				req.getSession().setAttribute(SESSION_CMS_DOMAIN, domain);
				log.info("getCMSDomain=> " + domain);
			} catch (MalformedURLException e) {
				e.printStackTrace();
			}
		}

		return domain;
	}

	public void printJson(String className, String methodName, Object req, Object res) {
		try {
			if (CommonContants.JSON_PRINT_ENABLED) {
				if (null != req) {
					log.info("URL=> " + request.getRequestURL().toString());
					log.info("METHOD=> " + request.getMethod());
					log.info("REQUEST=> " + mapper.writeValueAsString(req));
				}
				if (null != res) {
					log.info("RESPONSE=> " + mapper.writeValueAsString(res));
				}
			}
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
	}

	@SuppressWarnings("unchecked")
	public void loadBanners(HttpServletRequest req, BannerMtbService bannerMtbService, String bannerType,
			String sessionAttribute) {
		List<BannerVO> bannerVOs = (List<BannerVO>) req.getSession().getAttribute(sessionAttribute);
		if (bannerVOs == null || bannerVOs.isEmpty()) {
			bannerVOs = bannerMtbService.findAllByBannerType(bannerType);
			if (!bannerVOs.isEmpty()) {
				req.getSession().setAttribute(sessionAttribute, bannerVOs);
			}
		}
	}

	// TODO: Asynchronous
	@SuppressWarnings("unchecked")
	public void loadServices(HttpServletRequest req, PackageMtbService packageMtbService, String packageUid,
			String sessionAttribute) {

		LinkedHashMap<String, String> map = (LinkedHashMap<String, String>) req.getSession().getAttribute(sessionAttribute);

		if (map == null || map.isEmpty()) {
			map = new LinkedHashMap<>();
			PackageVO vo = packageMtbService.getServicesFromCacheByUId(packageUid);
			for (MenuVO menuVO : vo.getMenuVOs()) {
				map.put(menuVO.getMenuId(), menuVO.getAction());
			}
			
			if (!map.isEmpty()) {
				req.getSession().setAttribute(sessionAttribute, map);
				log.info("SESSION_SERVICES_MAP=> " + map);
			}
		}
	}
	
	public void constructFooter(HttpServletRequest req, boolean isMultiple) {

		List<FooterLinkVO> footerLinkVOs = footerLinkMtbService.findAll();
		List<FooterLinkVO> footerLinkTmpVOs = new ArrayList<FooterLinkVO>();
		LinkedHashMap<String, String> map = (LinkedHashMap<String, String>) req.getSession().getAttribute(SESSION_SERVICES_MAP);

		if (null != footerLinkVOs && !footerLinkVOs.isEmpty()) {

			String home = (String) req.getSession().getAttribute(SESSION_HOME_ACTION);
			String back = (String) req.getSession().getAttribute(SESSION_BACK_ACTION);

			if (isMultiple) {
				if (null != map && !map.isEmpty() && footerLinkVOs.size() > 1) {
					boolean flag = !StringUtils.isBlank(home) && !StringUtils.isBlank(back) && !home.equals(back);
					if (flag) {
						footerLinkVOs.get(0).setAction(home);
						footerLinkTmpVOs.add(footerLinkVOs.get(0));
					}
					if (footerLinkVOs.size() > 2) {
						List<FooterLinkVO> morefooterLinkVOs = new ArrayList<FooterLinkVO>();
						for (int i = 1; i < footerLinkVOs.size() - 1; i++) {
							if (i < 2) {
								footerLinkVOs.get(i).setAction(map.get(footerLinkVOs.get(i).getAction()));
								footerLinkTmpVOs.add(footerLinkVOs.get(i));
							} else {
								morefooterLinkVOs.add(footerLinkVOs.get(i));
								if (i == footerLinkVOs.size() - 2) {
									FooterLinkVO vo = new FooterLinkVO();
									vo.setMenuName("More");
									vo.setMenuId("MORE");
									vo.setLogoPath("/images/menu/0/icons8-others-64.png");
									footerLinkTmpVOs.add(vo);
								}
							}
						}
						req.getSession().setAttribute(SESSION_MORE_FOOTER_LIST, morefooterLinkVOs);
					}
				}
			}
			footerLinkVOs.get(footerLinkVOs.size() - 1).setAction(back);
			footerLinkTmpVOs.add(footerLinkVOs.get(footerLinkVOs.size() - 1));
		}
		req.getSession().setAttribute(SESSION_FOOTER_LIST, footerLinkTmpVOs);
	}

}
