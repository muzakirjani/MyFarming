package com.farm.controller;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.farm.api.controller.BaseController;
import com.farm.common.CommonUtil;
import com.farm.common.constants.URLContants;
import com.farm.mapper.service.AnimalMtbService;
import com.farm.mapper.vo.AnimalVO;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.DetailMenuVO;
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
@Tag(name = "5. AnimalController", description = "Animal Configuration APIs")
public class AnimalController extends BaseController {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Override
	public void baseData(HttpServletRequest req, String[] args) {
	}

	@Autowired
	AnimalMtbService animalMtbService;

	@Value("${farm.ignore.fields}")
	private String ignoreFields;

	@Value("${farm.secret.key}")
	private String secretKey;

	@PostMapping(value = SEARCH + ANIMALS)
	@Operation(summary = "Search Animal", description = "")
	public String getSearchList(HttpServletRequest req, @ModelAttribute AnimalVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String merchantUid = EMPTY;
		String packageUid = EMPTY;
		Map<String, String> map = null;
		try {
			String menuUid = (String) req.getParameter(MENU_UID);
			String subMenuId = (String) req.getParameter(SUB_MENU_ID);

			System.out.println("menuUid: " + menuUid);

			Map<String, List<SubMenuVO>> map1 = (Map<String, List<SubMenuVO>>) req.getSession().getAttribute(SESSION_SUB_MENU_MAP);

			List<SubMenuVO> subMenuVOs = map1.get(menuUid);
			Set<String> compSet = null;
			LinkedHashMap<String, String> compMap = null;

			for (SubMenuVO subMenuVO : subMenuVOs) {
				if (subMenuVO.getPriority() == 1) {
					List<DetailMenuVO> detailMenuVOs = subMenuVO.getDetailMenuVOs();
					compSet = new HashSet<>();
					compMap = new LinkedHashMap<>();
					for (DetailMenuVO detailMenuVO : detailMenuVOs) {

						if (detailMenuVO.getPriority() == 1) {
							Set<ComponentVO> componentVOs = detailMenuVO.getComponentVOs();
							for (ComponentVO componentVO : componentVOs) {
								String compIdVal = req.getParameter(componentVO.getCompId());
								/*
								 * if (componentVO.getRequired() && isEmptyOrNull(compId)) {
								 * sb.add("mandatory"); sb.add(componentVO.getCompId()); } else
								 */if (!isEmptyOrNull(compIdVal) && componentVO.getCompId().equalsIgnoreCase("filterBy")) {

									if (compIdVal.equals("date")) {
										String date = req.getParameter("date");
										if (!isEmptyOrNull(date)) {
											LocalDate date1 = getStringToDate(date, DATE_FORMAT_YYYY_MM_DD);
											LocalDate currentDate = LocalDate.now();
											if (currentDate.isBefore(date1)) {
												compSet.add("fromDate");
											}
										}
									} else if (compIdVal.equals("range")) {
										String fromDate = req.getParameter("fromDate");
										String toDate = req.getParameter("toDate");
										LocalDate date1 = null;
										LocalDate date2 = null;

										if (isEmptyOrNull(fromDate)) {
											compSet.add("fromDate");
										} else {
											date1 = getStringToDate(fromDate, DATE_FORMAT_YYYY_MM_DD);
										}
										if (isEmptyOrNull(toDate)) {
											compSet.add("toDate");
										} else {
											date2 = getStringToDate(toDate, DATE_FORMAT_YYYY_MM_DD);
										}
										if (date1.isAfter(date2)) {
											compSet.add("fromDate");
										} else if (date1.isAfter(date2)) {
											compSet.add("toDate");
										}
									}
								}

								componentVO.setValue(compIdVal == null ? EMPTY : compIdVal);

								if (!isEmptyOrNull(compIdVal)) {
									compMap.put(componentVO.getCompId(), compIdVal);
									System.out.println("compId: " + componentVO.getCompId() + "compVal: " + compIdVal);
								}
							}

						} else if (detailMenuVO.getPriority() == 2) {
							System.out.println("Set: " + compSet.toString());
							Set<ComponentVO> componentVOs = detailMenuVO.getComponentVOs();
							for (ComponentVO componentVO : componentVOs) {
								System.out.println("compName: " + componentVO.getCompName());
								if (!compSet.isEmpty() && compSet.contains(componentVO.getCompId())) {
									System.out.println("getLogoPath: " + componentVO.getLogoPath());
									componentVO.setLogoPath(componentVO.getLogoPath().replace("primary", "danger"));
									componentVO.setLogoPath(componentVO.getLogoPath().replace("success", "danger"));
								} else {
									componentVO.setLogoPath(componentVO.getLogoPath().replace("danger", "success"));
								}
							}
						}
					}
				}
			}

			// Search
			String merchantUidEnc = (String) req.getSession().getAttribute(SESSION_MERCHANT_UID);
			String packageUidEnc = (String) req.getSession().getAttribute(SESSION_PACKAGE_UID);
			String menuUidEnc = (String) req.getSession().getAttribute(SESSION_MENU_UID);

			map = CommonUtil.getDecryptedData(merchantUidEnc, secretKey);
			merchantUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(packageUidEnc, secretKey);
			packageUid = map.get(VAL1);

			System.out.println("merchantUid: " + merchantUid);
			System.out.println("packageUid: " + packageUid);

			compMap.put(MERCHANT_UID, merchantUid);
			compMap.put(PACKAGE_UID, packageUid);
			if (compSet.isEmpty()) {
				List<Map<String, String>> mapList = animalMtbService.getSearchList(compMap, ignoreFields, menuUidEnc, subMenuId);
				req.getSession().setAttribute(SESSION_ANIMAL_LIST, mapList);
				req.getSession().setAttribute(SESSION_ENABLE_LIST, YES);
			}

			map1.put(menuUid, subMenuVOs);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, null);
			log.info(className + methodName + END);
		}
		return PAGE_SUMMARY;
	}

	@GetMapping(PATH_MENU_UID + ANIMALS + PATH_SUB_MENU_ID + PATH_ANIMAL_UID)
	@Operation(summary = "Retrieve all Animals Sub-Menu List by MenuUid And SubMenuId", description = "")
	public String findAllListByMenuUidAndSubMenuIdAndAnimalUid(HttpServletRequest req, @PathVariable("menu-uid") String menuUidEnc,
			@PathVariable("sub-menu-id") String subMenuIdEnc, @PathVariable("animal-uid") String animalUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);
		log.info(className + methodName + "SUB_MENU_ID= " + subMenuIdEnc);

		String packageUid = EMPTY;
		String packageName = EMPTY;
		String menuUid = EMPTY;
		String menuName = EMPTY;
		String subMenuId = EMPTY;
		String subMenuName = EMPTY;
		Map<String, String> map = null;
		List<SubMenuVO> list = null;
		ComponentUtil compUtil = new ComponentUtil();
		Map<String, String> animalMap = null;
		try {

			String packageUidEnc = (String) req.getSession().getAttribute(SESSION_PACKAGE_UID);
			map = CommonUtil.getDecryptedData(packageUidEnc, secretKey);
			packageUid = map.get(VAL1);
			packageName = map.get(VAL2);

			map = CommonUtil.getDecryptedData(menuUidEnc, secretKey);
			menuUid = map.get(VAL1);
			menuName = map.get(VAL2);

			map = CommonUtil.getDecryptedData(subMenuIdEnc, secretKey);
			subMenuId = map.get(VAL1);
			subMenuName = map.get(VAL2);

			System.out.println("menuUid: " + menuUid);
			System.out.println("subMenuId: " + subMenuId);

			String breadcrumb = compUtil.getbreadcrumbComponent(packageName, menuName, subMenuName);
			req.getSession().setAttribute(SESSION_BREAD_CRUMB, breadcrumb);

			System.out.println("animalUid:::::::: " + animalUid);
			AnimalVO vo = animalMtbService.findByUid(animalUid);
			if (null != vo) {
				animalMap = CommonUtil.printFieldNamesAndValues(vo);
			}

			Map<String, List<SubMenuVO>> map1 = (Map<String, List<SubMenuVO>>) req.getSession().getAttribute(SESSION_SUB_MENU_MAP);

			List<SubMenuVO> subMenuVOs = map1.get(menuUid);

			for (SubMenuVO subMenuVO : subMenuVOs) {
				if (subMenuVO.getSubMenuId().equals(subMenuId)) {
					List<DetailMenuVO> detailMenuVOs = subMenuVO.getDetailMenuVOs();
					for (DetailMenuVO detailMenuVO : detailMenuVOs) {
						if (detailMenuVO.getPriority() == 1) {
							Set<ComponentVO> componentVOs = detailMenuVO.getComponentVOs();
							for (ComponentVO componentVO : componentVOs) {
								String compId = animalMap.get(componentVO.getCompId());
								componentVO.setValue(compId == null ? EMPTY : compId);
							}
						}
					}
				}
			}

			map1.put(menuUid, subMenuVOs);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, list);
			log.info(className + methodName + END);
		}

		return forwardJsp(subMenuId);
	}

	@PostMapping(value = ANIMALS + PATH_SUB_MENU_ID)
	@Operation(summary = "submit Animal", description = "")
	public String submitAnimal(HttpServletRequest req, @ModelAttribute AnimalVO vo, @PathVariable("sub-menu-id") String subMenuIdEnc) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		String forward = PAGE_SUMMARY;
		String merchantUid = EMPTY;
		String packageUid = EMPTY;
		String subMenuId = EMPTY;
		String subMenu = EMPTY;
		Map<String, String> map = null;
		try {
			req.getSession().setAttribute(SESSION_SUBMIT_STATUS, "bg-primary");
			String animalUid = (String) req.getParameter("animalUid");
			String menuUid = (String) req.getParameter("menuUid");
			String menuUidEnc = (String) req.getSession().getAttribute(SESSION_MENU_UID);
			String merchantUidEnc = (String) req.getSession().getAttribute(SESSION_MERCHANT_UID);
			String packageUidEnc = (String) req.getSession().getAttribute(SESSION_PACKAGE_UID);
			map = CommonUtil.getDecryptedData(merchantUidEnc, secretKey);
			merchantUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(packageUidEnc, secretKey);
			packageUid = map.get(VAL1);

			map = CommonUtil.getDecryptedData(subMenuIdEnc, secretKey);
			subMenuId = map.get(VAL1);
			subMenu = subMenuId.split(UNDER_SQUARE)[1];

			System.out.println("menuUid: " + menuUid);
			System.out.println("subMenu: " + subMenu);
			System.out.println("animalUid: " + animalUid);

			vo.setMerchantUid(merchantUid);
			vo.setPackageUid(packageUid);

			Map<String, List<SubMenuVO>> map1 = (Map<String, List<SubMenuVO>>) req.getSession().getAttribute(SESSION_SUB_MENU_MAP);

			List<SubMenuVO> subMenuVOs = map1.get(menuUid);
			Set<String> compSet = null;

			if (!isEmptyOrNull(subMenu) && "DELETE".equalsIgnoreCase(subMenu) && !isEmptyOrNull(animalUid)) {

				AnimalVO animalVO = animalMtbService.findByUid(animalUid);
				if (animalVO != null) {
					System.out.println("Soft delete Animal");
					animalVO.setStatus(false);
					animalMtbService.updateByUid(animalUid, animalVO);
					req.getSession().removeAttribute(SESSION_ANIMAL_LIST);
				}
			} else {

				for (SubMenuVO subMenuVO : subMenuVOs) {
					if (subMenuVO.getSubMenuId().equals(subMenuId)) {
						List<DetailMenuVO> detailMenuVOs = subMenuVO.getDetailMenuVOs();
						compSet = new HashSet<>();
						for (DetailMenuVO detailMenuVO : detailMenuVOs) {

							if (detailMenuVO.getPriority() == 1) {
								Set<ComponentVO> componentVOs = detailMenuVO.getComponentVOs();
								for (ComponentVO componentVO : componentVOs) {
									String compId = req.getParameter(componentVO.getCompId());
									if (componentVO.getRequired() != null && componentVO.getRequired() && isEmptyOrNull(compId)) {
										compSet.add("mandatory");
										compSet.add(componentVO.getCompId());
									} else if (!isEmptyOrNull(subMenu) && "ADDNEW".equalsIgnoreCase(subMenu) && !isEmptyOrNull(compId)
											&& componentVO.getCompId().equalsIgnoreCase("animalId")) {

										AnimalVO animalVO = animalMtbService.findByAnimalId(merchantUid, packageUid, compId);
										if (animalVO != null) {
											compSet.add(componentVO.getCompId());
										}
									} else if (!isEmptyOrNull(compId) && (componentVO.getCompId().equalsIgnoreCase("dateOfBirth")
											|| componentVO.getCompId().equalsIgnoreCase("dateOfExpiry")
											|| componentVO.getCompId().equalsIgnoreCase("dateOfSale"))) {

										LocalDate date = getStringToDate(compId, DATE_FORMAT_YYYY_MM_DD);
										LocalDate currentDate = LocalDate.now();

										System.out.println("date: " + date + " currentDate: " + currentDate);
										if (currentDate.isBefore(date)) {
											compSet.add(componentVO.getCompId());
										}
									} else if (isEmptyOrNull(compId) && componentVO.getCompId().equalsIgnoreCase("salePrice")) {
										String dateOfSale = req.getParameter("dateOfSale");
										if (!isEmptyOrNull(dateOfSale)) {
											compSet.add(componentVO.getCompId());
										}
									} else if (isEmptyOrNull(compId) && componentVO.getCompId().equalsIgnoreCase("remarks")) {
										String dateOfExpiry = req.getParameter("dateOfExpiry");
										if (!isEmptyOrNull(dateOfExpiry)) {
											compSet.add(componentVO.getCompId());
										}
									}

									componentVO.setValue(compId == null ? EMPTY : compId);

								}
							} else if (detailMenuVO.getPriority() == 2) {
								System.out.println("Set: " + compSet.toString());
								Set<ComponentVO> componentVOs = detailMenuVO.getComponentVOs();
								for (ComponentVO componentVO : componentVOs) {
									if (!compSet.isEmpty() && compSet.contains(componentVO.getCompId())) {
										componentVO.setLogoPath(componentVO.getLogoPath().replace("primary", "danger"));
										componentVO.setLogoPath(componentVO.getLogoPath().replace("success", "danger"));
										req.getSession().setAttribute(SESSION_SUBMIT_STATUS, "bg-danger");
									} else {
										componentVO.setLogoPath(componentVO.getLogoPath().replace("danger", "success"));
									}
								}
							}
						}
					}
				}

				if (compSet.isEmpty()) {
					if (!isEmptyOrNull(subMenu) && "EDIT".equalsIgnoreCase(subMenu) && null != animalUid) {
						vo.setAnimalUid(animalUid);
						animalMtbService.updateByUid(animalUid, vo);
					} else if (!isEmptyOrNull(subMenu) && "ADDNEW".equalsIgnoreCase(subMenu) && isEmptyOrNull(animalUid)) {
						vo.setAnimalUid(animalUid);
						animalMtbService.save(vo);
					}
					req.getSession().removeAttribute(SESSION_ANIMAL_LIST);
				} else {
					forward = forwardJsp(subMenuId);
				}
			}

			map1.put(menuUid, subMenuVOs);
			LinkedHashMap<String, String> compMap = new LinkedHashMap<>();
			compMap.put(MERCHANT_UID, merchantUid);
			compMap.put(PACKAGE_UID, packageUid);
			List<Map<String, String>> mapList = animalMtbService.getSearchList(compMap, ignoreFields, menuUidEnc, "ANIMAL_SUMMARY");
			req.getSession().setAttribute(SESSION_ANIMAL_LIST, mapList);

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		} finally {
			printJson(methodName, methodName, null, null);
			log.info(className + methodName + END);
		}
		return forward;
	}

}
