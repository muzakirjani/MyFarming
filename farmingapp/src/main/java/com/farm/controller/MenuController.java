package com.farm.controller;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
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
import com.farm.mapper.service.BannerMtbService;
import com.farm.mapper.service.FooterLinkMtbService;
import com.farm.mapper.service.MenuMtbService;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.service.SubComponentMtbService;
import com.farm.mapper.service.SubMenuMtbService;
import com.farm.mapper.vo.FooterLinkVO;
import com.farm.mapper.vo.MenuCategoryVO;
import com.farm.mapper.vo.MenuVO;
import com.farm.mapper.vo.PackageVO;
import com.farm.mapper.vo.SubComponentVO;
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
@Tag(name = "3. MenuController", description = "Menu Configuration APIs")
public class MenuController extends BaseController {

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
	PackageMtbService packageMtbService;

	@Autowired
	MenuMtbService menuMtbService;

	@Autowired
	SubMenuMtbService subMenuMtbService;

	@Autowired
	SubComponentMtbService subComponentMtbService;

	@Autowired
	BannerMtbService bannerMtbService;
	
	@Autowired
	FooterLinkMtbService footerLinkMtbService;

	@Value("${farm.secret.key}")
	private String secretKey;

	@GetMapping(PATH_PACKAGE_UID + MENUS)
	@Operation(summary = "Retrieve all Menu List by PackageUid", description = "")
	public String findAllByPackageUid(HttpServletRequest req, @PathVariable("package-uid") String packageUidEnc) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String packageUid = EMPTY;
		String merchantUid = EMPTY;
		Map<String, String> map = null;
		PackageVO vo = null;
		MenuCategoryVO menuCategoryVO1 = null;
		MenuCategoryVO menuCategoryVO2 = null;
		List<MenuCategoryVO> menuList = new ArrayList<>();
		List<MenuCategoryVO> sideMenuList = new ArrayList<>();
		ComponentUtil compUtil = new ComponentUtil();
		String param0 = null;
		String param1 = null;
		try {
			baseData(req, new String[] { SESSION_BREAD_CRUMB, SESSION_PACKAGE_BANNERS });

			// Banner Generation
			loadBanners(req, bannerMtbService, PACKAGE, SESSION_PACKAGE_BANNERS);

			String merchantUidEnc = (String) req.getSession().getAttribute(SESSION_MERCHANT_UID);
			map = CommonUtil.getDecryptedData(merchantUidEnc, secretKey);
			merchantUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(packageUidEnc, secretKey);
			packageUid = map.get(VAL1);

			vo = packageMtbService.findByUId(packageUid);

			// get list of menu-categories
			List<SubComponentVO> subComponentVOs = subComponentMtbService.findAllByComponentId("menuCategory");

			for (SubComponentVO subComponentVO : subComponentVOs) {

				// Menu Page
				menuCategoryVO1 = new MenuCategoryVO();
				BeanUtils.copyProperties(subComponentVO, menuCategoryVO1);
				System.out.println("merchantUidEnc: " + merchantUidEnc);
				System.out.println("menuCategoryVO1.getAction(): " + menuCategoryVO1.getAction());
				menuCategoryVO1.setAction(MessageFormat.format(menuCategoryVO1.getAction() != null ? menuCategoryVO1.getAction() : EMPTY, merchantUidEnc));

				if (menuCategoryVO1.getSubCompName().equalsIgnoreCase("HOME")) {
					menuCategoryVO1.setLogoPath1(menuCategoryVO1.getLogoPath().replace(TWO, ZERO));
				} else {
					menuCategoryVO1.setLogoPath1(menuCategoryVO1.getLogoPath().replace(TWO, TWO));
				}

				// Side Menu
				menuCategoryVO2 = new MenuCategoryVO();
				BeanUtils.copyProperties(subComponentVO, menuCategoryVO2);
				menuCategoryVO2.setAction(MessageFormat.format(menuCategoryVO1.getAction() != null ? menuCategoryVO1.getAction() : EMPTY, merchantUidEnc));

				for (MenuVO menuVO : vo.getMenuVOs()) {

					if (!isEmptyOrNull(menuCategoryVO1.getSubCompId()) && !isEmptyOrNull(menuVO.getMenuCategory())
							&& menuCategoryVO1.getSubCompId().equals(menuVO.getMenuCategory())) {

						String action = null;
						// Home priority should be 1 always
						if (menuVO.getMenuId().equalsIgnoreCase("HOME")) {
							action = MessageFormat.format(menuVO.getAction(), merchantUidEnc);

							// Back flow
							req.getSession().setAttribute(SESSION_HOME_ACTION, action);
							req.getSession().setAttribute(SESSION_BACK_ACTION, action);

						} else {
							param0 = CommonUtil.getEncryptedData(menuVO.getMenuUid(), secretKey);
							param1 = CommonUtil.getEncryptedData(menuVO.getMenuId() + "_SUMMARY", secretKey);
							action = MessageFormat.format(menuVO.getAction(), param0, param1, "00");
						}
						menuVO.setAction(action);
						if (menuVO.getLogoPath() != null && menuVO.getLogoPath().contains("general")) {
							menuVO.setLogoPath(menuVO.getLogoPath().replace("general", vo.getPackageName().toLowerCase()));
						}

						menuVO.setLogoPath1(menuVO.getLogoPath().replace(ZERO, ONE));
						menuCategoryVO1.getMenuVOs().add(menuVO);

						MenuVO menuVO2 = new MenuVO();
						BeanUtils.copyProperties(menuVO, menuVO2);
						menuVO2.setLogoPath1(menuVO2.getLogoPath().replace(ZERO, ZERO));
						menuCategoryVO2.setLogoPath(menuCategoryVO2.getLogoPath().replace(TWO, ZERO));
						menuCategoryVO2.getMenuVOs().add(menuVO2);
					}
				}
				menuList.add(menuCategoryVO1);
				sideMenuList.add(menuCategoryVO2);
			}
			System.out.println("sideMenuList: " + sideMenuList);

			String breadcrumb = compUtil.getbreadcrumbComponent(vo.getPackageName(), null, null);
			
			req.getSession().setAttribute(SESSION_PACKAGE_UID, packageUidEnc);
			req.getSession().setAttribute(SESSION_PACKAGE_ID, vo.getPackageId());
			req.getSession().setAttribute(SESSION_PACKAGE_NAME, vo.getPackageName());
			req.getSession().setAttribute(SESSION_MENU_LIST, menuList);
			req.getSession().setAttribute(SESSION_SIDE_MENU_LIST, sideMenuList);
			req.getSession().setAttribute(SESSION_BREAD_CRUMB, breadcrumb);
			
			constructFooter(req, false);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, packageUid, vo.getMenuVOs());
			log.info(className + methodName + END);
		}
		return PAGE_MENU;
	}

	private List<SubComponentVO> loadFooter() {
		List<SubComponentVO> footerList = new ArrayList<>();
		List<SubComponentVO> footerListTmp = subComponentMtbService.findAllByComponentId("footer");
		List<FooterLinkVO> FooterLinkVOs = footerLinkMtbService.findAll();

		/*
		 * for (SubComponentVO subComponentVO : footerListTmp) { for (FooterLinkVO
		 * footerLinkVO : FooterLinkVOs) { if (null != subComponentVO && null !=
		 * footerLinkVO &&
		 * subComponentVO.getSubCompId().equals(footerLinkVO.getSubMenuId()) && null !=
		 * footerLinkVO.getName() && footerLinkVO.getName()) {
		 * footerList.add(subComponentVO); continue; } }
		 * 
		 * }
		 */
		return footerList;
	}
}
