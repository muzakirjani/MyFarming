package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.MenuMtb;
import com.farm.factory.entity.SubMenuMtb;
import com.farm.factory.manage.dao.MenuMtbDao;
import com.farm.factory.manage.dao.SubMenuMtbDao;
import com.farm.mapper.service.MenuMtbService;
import com.farm.mapper.vo.MenuVO;
import com.farm.mapper.vo.SubMenuVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MenuMtbServiceImpl extends CommonUtil implements MenuMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	MenuMtbDao menuMtbDao;

	@Autowired
	SubMenuMtbDao subMenuMtbDao;

	@Override
	public List<MenuVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MenuVO> voList = new ArrayList<>();
		List<MenuMtb> mtbList = menuMtbDao.findAll();

		for (MenuMtb mtb : mtbList) {
			MenuVO vo = new MenuVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	@Cacheable(value = "MenuVO", key = "#menuUid")
	public MenuVO findByUId(String menuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MenuVO vo = new MenuVO();
		MenuMtb mtb = menuMtbDao.findByUId(menuUid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(menuUid, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public MenuVO save(MenuVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MenuMtb mtb = new MenuMtb();
		BeanUtils.copyProperties(vo, mtb);

		mtb.setMenuUid(null);
		if (!isEmptyOrNull(vo.getMenuId())) {
			mtb.setMenuId(formatId(vo.getMenuId()));
		} else {
			mtb.setMenuId(formatId(vo.getMenuName()));
		}
		mtb.setStatus(true);
		mtb.setActionType(vo.getActionType().toUpperCase());
		mtb.setLastAction(INSERT); // I-Insert
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setCreatedDate(new Timestamp(new Date().getTime()));

		mtb = menuMtbDao.save(mtb);
		BeanUtils.copyProperties(mtb, vo);
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public MenuVO updateByUid(String menuUid, MenuVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MenuMtb mtb = menuMtbDao.findByUId(menuUid);
		if (mtb != null) {
			mtb.setMenuCategory(!isEmptyOrNull(vo.getMenuCategory()) ? vo.getMenuCategory() : mtb.getMenuCategory());
			mtb.setMenuId(!isEmptyOrNull(vo.getMenuId()) ? vo.getMenuId() : mtb.getMenuId());
			mtb.setMenuName(!isEmptyOrNull(vo.getMenuName()) ? vo.getMenuName() : mtb.getMenuName());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = menuMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "Menu not exist");
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByUid(String menuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		menuMtbDao.deleteByUid(menuUid);

		log.info(className + methodName + END);
	}

	/**
	 * To get SubMenuMtb List mapped By MenuMtb
	 */
	private void getMappingList(String uid, MenuVO menuVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		menuVO.setSubMenuVOs(new ArrayList<>());
		List<SubMenuMtb> subMenuMtbs = subMenuMtbDao.findAllByMenuUid(uid);

		for (SubMenuMtb mtb : subMenuMtbs) {
			SubMenuVO subMenuVO = new SubMenuVO();
			BeanUtils.copyProperties(mtb, subMenuVO);
			menuVO.getSubMenuVOs().add(subMenuVO);
		}
		log.info(className + methodName + END);
	}
}
