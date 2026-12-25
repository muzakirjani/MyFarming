package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.DetailMenuMtb;
import com.farm.factory.entity.SubMenuMtb;
import com.farm.factory.manage.dao.ComponentMtbDao;
import com.farm.factory.manage.dao.DetailMenuMtbDao;
import com.farm.factory.manage.dao.SubMenuMtbDao;
import com.farm.mapper.service.DetailMenuMtbService;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.DetailMenuVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DetailMenuMtbServiceImpl extends CommonUtil implements DetailMenuMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	SubMenuMtbDao subMenuMtbDao;

	@Autowired
	DetailMenuMtbDao detailMenuMtbDao;

	@Autowired
	ComponentMtbDao componentMtbDao;

	@Override
	public List<DetailMenuVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<DetailMenuVO> voList = new ArrayList<>();
		List<DetailMenuMtb> mtbList = detailMenuMtbDao.findAll();

		for (DetailMenuMtb mtb : mtbList) {
			DetailMenuVO vo = new DetailMenuVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public DetailMenuVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuVO vo = new DetailMenuVO();
		DetailMenuMtb mtb = detailMenuMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(uid, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public DetailMenuVO save(DetailMenuVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuMtb mtb = new DetailMenuMtb();
		BeanUtils.copyProperties(vo, mtb);

		SubMenuMtb subMenuMtb = subMenuMtbDao.findByUId(vo.getSubMenuUid());

		if (null != subMenuMtb) {
			mtb.setSubMenuMtb(subMenuMtb);
			mtb.setDetailMenuUid(null);
			if (!isEmptyOrNull(vo.getDetailMenuId())) {
				mtb.setDetailMenuId(formatId(vo.getDetailMenuId()));
			} else {
				mtb.setDetailMenuId(formatId(subMenuMtb.getSubMenuId() + UNDER_SQUARE + vo.getDetailMenuName()));
			}
			mtb.setStatus(true);
			mtb.setActionType(vo.getActionType().toUpperCase());
			mtb.setLastAction(INSERT); // I-Insert
			mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
			mtb.setCreatedDate(new Timestamp(new Date().getTime()));

			mtb = detailMenuMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public DetailMenuVO updateByUid(String detailMenuUid, DetailMenuVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuMtb mtb = detailMenuMtbDao.findByUId(detailMenuUid);
		SubMenuMtb subMenuMtb = subMenuMtbDao.findByUId(detailMenuUid);

		if (null != subMenuMtb && null != mtb) {
			mtb.setSubMenuMtb(subMenuMtb);
			mtb.setDetailMenuId(!isEmptyOrNull(vo.getDetailMenuId()) ? vo.getDetailMenuId() : mtb.getDetailMenuId());
			mtb.setDetailMenuName(
					!isEmptyOrNull(vo.getDetailMenuName()) ? vo.getDetailMenuName() : mtb.getDetailMenuName());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = detailMenuMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "DetailMenu not exist");
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByUid(String detailMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		detailMenuMtbDao.deleteByUid(detailMenuUid);

		log.info(className + methodName + END);
	}

	@Override
	public DetailMenuVO updateDetailMenuAndComponentMapping(String detailMenuUid, List<String> components) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuVO vo = new DetailMenuVO();
		DetailMenuMtb detailMenuMtb = detailMenuMtbDao.findByUId(detailMenuUid);

		if (null != detailMenuMtb && !components.isEmpty()) {
			detailMenuMtb.setComponentMtbs(new HashSet<>());
			detailMenuMtb = detailMenuMtbDao.save(detailMenuMtb);

			for (String compUid : components) {
				detailMenuMtb.getComponentMtbs().add(componentMtbDao.findByUId(compUid));
			}
			detailMenuMtb = detailMenuMtbDao.save(detailMenuMtb);
			BeanUtils.copyProperties(detailMenuMtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public List<DetailMenuVO> findAllBySubMenuUid(String subMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<DetailMenuVO> voList = new ArrayList<>();
		List<DetailMenuMtb> detailMenuMtbs = detailMenuMtbDao.findAllBySubMenuUid(subMenuUid);

		System.out.println("List:" + detailMenuMtbs);
		for (DetailMenuMtb mtb : detailMenuMtbs) {
			DetailMenuVO vo = new DetailMenuVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	/**
	 * To get ComponentMtb List mapped By DetailMenuMtb
	 */
	private void getMappingList(String uid, DetailMenuVO detailMenuVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		detailMenuVO.setComponentVOs(new HashSet<>());
		List<Object[]> componentMtbs = componentMtbDao.findAllByDetailMenuUid(uid);

		for (Object[] mtb : componentMtbs) {
			ComponentVO componentVO = new ComponentVO();
			BeanUtils.copyProperties(mtb, componentVO);
			detailMenuVO.getComponentVOs().add(componentVO);
		}
		log.info(className + methodName + END);
	}
}
