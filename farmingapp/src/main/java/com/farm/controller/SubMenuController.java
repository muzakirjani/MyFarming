package com.farm.controller;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.farm.api.controller.BaseController;
import com.farm.common.CommonUtil;
import com.farm.common.constants.URLContants;
import com.farm.mapper.service.AnimalMtbService;
import com.farm.mapper.service.BannerMtbService;
import com.farm.mapper.service.ComponentMtbService;
import com.farm.mapper.service.DetailMenuMtbService;
import com.farm.mapper.service.FooterLinkMtbService;
import com.farm.mapper.service.MenuMtbService;
import com.farm.mapper.service.SubComponentMtbService;
import com.farm.mapper.service.SubMenuMtbService;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.DetailMenuVO;
import com.farm.mapper.vo.FooterLinkVO;
import com.farm.mapper.vo.MenuVO;
import com.farm.mapper.vo.SubComponentVO;
import com.farm.mapper.vo.SubMenuVO;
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
@Tag(name = "4. SubMenuController", description = "Sub-Menu Configuration APIs")
public class SubMenuController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
		StringBuilder sb = new StringBuilder();
		for (String arr : args) {
			req.getSession().removeAttribute(arr);
			sb.append(arr).append(PIPE_SYMBOL);
		}
		log.debug("RESET SESSION: " + sb.toString());
	}

	@Autowired
	MenuMtbService menuMtbService;
	
	@Autowired
	SubMenuMtbService subMenuMtbService;

	@Autowired
	DetailMenuMtbService detailMenuMtbService;

	@Autowired
	ComponentMtbService componentMtbService;

	@Autowired
	SubComponentMtbService subComponentMtbService;

	@Autowired
	AnimalMtbService animalMtbService;

	@Autowired
	BannerMtbService bannerMtbService;
	
	

	@Value("${farm.ignore.fields}")
	private String ignoreFields;

	@Value("${farm.secret.key}")
	private String secretKey;

	@Value("${farm.summary.animal.list}")
	private String animalList;

	@GetMapping(PATH_MENU_UID + SUB_MENUS + ID + PATH_ANIMAL_UID)
	@Operation(summary = "Retrieve all Sub-Menu List by MenuUid And SubMenuId", description = "")
	public String findAllByMenuUidAndSubMenuUid(HttpServletRequest req, @PathVariable("menu-uid") String menuUidEnc,
			@PathVariable("id") String subMenuIdEnc, @PathVariable("animal-uid") String animalUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);
		log.info(className + methodName + "SUB_MENU_ID= " + subMenuIdEnc);

		String packageUid = EMPTY;
		String menuUid = EMPTY;
		String subMenuId = EMPTY;
		Map<String, String> map = null;
		Map<String, List<SubMenuVO>> subMenuMap = null;
		List<SubMenuVO> list = null;
		ComponentUtil compUtil = new ComponentUtil();
		try {
			baseData(req, new String[] { SESSION_BREAD_CRUMB, SESSION_BACK_ACTION });
			req.getSession().setAttribute(SESSION_SUBMIT_STATUS, "bg-primary");
			subMenuMap = (Map<String, List<SubMenuVO>>) req.getSession().getAttribute(SESSION_SUB_MENU_MAP);

			if (null == subMenuMap) {
				subMenuMap = new HashMap<>();
			}

			String merchantUidEnc = (String) req.getSession().getAttribute(SESSION_MERCHANT_UID);
			String packageUidEnc = (String) req.getSession().getAttribute(SESSION_PACKAGE_UID);
			String packageId = (String) req.getSession().getAttribute(SESSION_PACKAGE_ID);
			String packageName = (String) req.getSession().getAttribute(SESSION_PACKAGE_NAME);

			map = CommonUtil.getDecryptedData(merchantUidEnc, secretKey);
			String merchantUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(packageUidEnc, secretKey);
			packageUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(menuUidEnc, secretKey);
			menuUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(subMenuIdEnc, secretKey);
			subMenuId = map.get(VAL1);

			System.out.println("packageId: " + packageId);
			System.out.println("menuUid: " + menuUid);
			System.out.println("subMenuId: " + subMenuId);
			
			MenuVO menuVO  = menuMtbService.findByUId(menuUid);
			String menuName = menuVO.getMenuName();
			String subMenuName = EMPTY;
			String subMenuLogoPath = EMPTY;
			for(SubMenuVO subMenuVO: menuVO.getSubMenuVOs()) {
				if(subMenuVO.getSubMenuId().equals(subMenuId)) {
					subMenuName = subMenuVO.getSubMenuName();
					subMenuLogoPath = "<i class=\""+subMenuVO.getLogoPath()+"\"></i>";
					break;
				}
			}
			
			String breadcrumb = compUtil.getbreadcrumbComponent(packageName, menuName, subMenuLogoPath+" "+subMenuName);
			req.getSession().setAttribute(SESSION_BREAD_CRUMB, breadcrumb);

			list = (null != subMenuMap && !subMenuMap.isEmpty()) ? subMenuMap.get(menuUid) : null;

			if (list == null) {
				list = subMenuMtbService.findAllByMenuUid(menuUid);
				log.info("LIST SIZE=> " + list.size());
				if (null != list && !list.isEmpty()) {
					for (SubMenuVO subMenuVO : list) {
						List<DetailMenuVO> detailMenuVOs = detailMenuMtbService.findAllBySubMenuUid(subMenuVO.getSubMenuUid());

						for (DetailMenuVO detailMenuVO : detailMenuVOs) {
							List<ComponentVO> componentVOs = componentMtbService.findAllByDetailMenuUid(detailMenuVO.getDetailMenuUid());

							for (ComponentVO componentVO : componentVOs) {
								
								List<SubComponentVO> subComponentVOs = subComponentMtbService.findAllByComponentUidAndPackageId(componentVO.getCompUid(), packageId);

								componentVO.getSubComponentVOs().addAll(subComponentVOs);

							}
							detailMenuVO.getComponentVOs().addAll(componentVOs);

							if (!isEmptyOrNull(detailMenuVO.getAction())) {
								String param0 = CommonUtil.getEncryptedData(subMenuVO.getSubMenuId(), subMenuVO.getSubMenuName(), secretKey);
								detailMenuVO.setAction(MessageFormat.format(detailMenuVO.getAction(), param0));
							}

						}
						String param1 = CommonUtil.getEncryptedData(subMenuVO.getSubMenuId(), secretKey);
						subMenuVO.setAction(
								MessageFormat.format(subMenuVO.getAction() != null ? subMenuVO.getAction() : EMPTY, menuUidEnc, param1, animalUid));
						subMenuVO.getDetailMenuVOs().addAll(detailMenuVOs);

						// Banner Generation
						if (subMenuId.equals(subMenuVO.getSubMenuId())) {
							loadBanners(req, bannerMtbService, MENU, SESSION_MENU_BANNERS);
						}
					}
					subMenuMap.put(menuUid, list);

					req.getSession().setAttribute(SESSION_SUB_MENU_MAP, subMenuMap);
					log.info("SubMenuVOS Fetching from DB: " + subMenuMap);
				}
			} else {
				log.info("SubMenuVOS Fetching from session");

				for (SubMenuVO subMenuVO : list) {
					for (DetailMenuVO detailMenuVO : subMenuVO.getDetailMenuVOs()) {
						if (detailMenuVO.getPriority() == 1) {
							Set<ComponentVO> componentVOs = detailMenuVO.getComponentVOs();
							for (ComponentVO componentVO : componentVOs) {
								componentVO.setValue(EMPTY);
							}
							break;
						}
					}
				}
				subMenuMap.put(menuUid, list);
				req.getSession().setAttribute(SESSION_SUB_MENU_MAP, subMenuMap);
			}
			req.getSession().setAttribute(SESSION_MENU_UID, menuUidEnc);
			req.getSession().setAttribute(SESSION_SEL_MENU_UID, menuUid);
			req.getSession().setAttribute(SESSION_SEL_MENU_NAME, menuName);
			req.getSession().setAttribute(SESSION_ENABLE_LIST, YES);
			
			String backAction = "/app/v1/"+req.getSession().getAttribute(SESSION_PACKAGE_UID)+"/menus";
			req.getSession().setAttribute(SESSION_BACK_ACTION, backAction);

			LinkedHashMap<String, String> compMap = new LinkedHashMap<>();
			if (menuName.equalsIgnoreCase("Animal") && animalList.contains(packageName)) { // Search LinkedHashMap<String, String>
				compMap = new LinkedHashMap<>();
				compMap.put(MERCHANT_UID, merchantUid);
				compMap.put(PACKAGE_UID, packageUid);
				List<Map<String, String>> mapList = animalMtbService.getSearchList(compMap, ignoreFields, menuUidEnc, subMenuId);
				req.getSession().setAttribute(SESSION_ANIMAL_LIST, mapList);
				req.getSession().setAttribute(SESSION_ADD_NEW, "Y");

			}
			 
			constructFooter(req, true);
			
		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}

		return forwardJsp(subMenuId);
	}
	
	

}
