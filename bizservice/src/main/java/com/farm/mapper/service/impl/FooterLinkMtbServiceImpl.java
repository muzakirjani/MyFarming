package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.FooterLinkMtb;
import com.farm.factory.manage.dao.FooterLinkMtbDao;
import com.farm.mapper.service.FooterLinkMtbService;
import com.farm.mapper.vo.FooterLinkVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FooterLinkMtbServiceImpl extends CommonUtil implements FooterLinkMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	FooterLinkMtbDao FooterLinkMtbDao;

	@Override
	public List<FooterLinkVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<FooterLinkVO> voList = new ArrayList<>();
		List<FooterLinkMtb> mtbList = FooterLinkMtbDao.findAll();

		for (FooterLinkMtb mtb : mtbList) {
			if (mtb.getStatus() == null || mtb.getStatus()) {
				FooterLinkVO vo = new FooterLinkVO();
				BeanUtils.copyProperties(mtb, vo);
				voList.add(vo);
			}
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public FooterLinkVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkVO vo = new FooterLinkVO();
		FooterLinkMtb mtb = FooterLinkMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public FooterLinkVO findByMenuId(String subMenuId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkVO vo = new FooterLinkVO();
		FooterLinkMtb mtb = FooterLinkMtbDao.findByMenuId(subMenuId);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public FooterLinkVO save(FooterLinkVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkMtb mtb = new FooterLinkMtb();
		BeanUtils.copyProperties(vo, mtb);
		mtb.setFooterLinkUid(null);
		mtb.setStatus(true);
		mtb.setLastAction(INSERT); // I-Insert
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setCreatedDate(new Timestamp(new Date().getTime()));

		mtb = FooterLinkMtbDao.save(mtb);
		BeanUtils.copyProperties(mtb, vo);
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public FooterLinkVO updateByUid(String FooterLinkUid, FooterLinkVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkMtb mtb = FooterLinkMtbDao.findByUId(FooterLinkUid);

		if (null != mtb) {
			mtb.setMenuId(!isEmptyOrNull(vo.getMenuId()) ? vo.getMenuId() : mtb.getMenuId());
			mtb.setMenuName(vo.getMenuName() != null ? vo.getMenuName() : mtb.getMenuName());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = FooterLinkMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "Footer Link not exist");
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByUid(String componentUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		FooterLinkMtbDao.deleteByUid(componentUid);

		log.info(className + methodName + END);
	}

}
