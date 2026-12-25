package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.ComponentMtb;
import com.farm.factory.entity.SubComponentMtb;
import com.farm.factory.manage.dao.ComponentMtbDao;
import com.farm.factory.manage.dao.SubComponentMtbDao;
import com.farm.mapper.service.SubComponentMtbService;
import com.farm.mapper.vo.SubComponentVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SubComponentMtbServiceImpl extends CommonUtil implements SubComponentMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	ComponentMtbDao componentMtbDao;

	@Autowired
	SubComponentMtbDao subComponentMtbDao;

	@Override
	public List<SubComponentVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> voList = new ArrayList<>();
		List<SubComponentMtb> mtbList = subComponentMtbDao.findAll();

		for (SubComponentMtb mtb : mtbList) {
			SubComponentVO vo = new SubComponentVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public SubComponentVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubComponentVO vo = new SubComponentVO();
		SubComponentMtb mtb = subComponentMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public SubComponentVO save(SubComponentVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubComponentMtb mtb = new SubComponentMtb();
		BeanUtils.copyProperties(vo, mtb);

		ComponentMtb componentMtb = componentMtbDao.findByUId(vo.getCompUid());
		if (null != componentMtb) {
			mtb.setComponentMtb(componentMtb);
			mtb.setSubCompUid(null);
			mtb.setPackageId(!isEmptyOrNull(vo.getPackageId()) ? vo.getPackageId() : COMMON);
			mtb.setStatus(true);
			mtb.setLastAction(INSERT); // I-Insert
			mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
			mtb.setCreatedDate(new Timestamp(new Date().getTime()));

			mtb = subComponentMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public SubComponentVO updateByUid(String subComponentUid, SubComponentVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubComponentMtb mtb = subComponentMtbDao.findByUId(subComponentUid);
		ComponentMtb componentMtb = componentMtbDao.findByUId(vo.getCompUid());

		if (null != componentMtb && null != mtb) {
			mtb.setComponentMtb(componentMtb);
			mtb.setSubCompId(!isEmptyOrNull(vo.getSubCompId()) ? vo.getSubCompId() : mtb.getSubCompId());
			mtb.setSubCompName(!isEmptyOrNull(vo.getSubCompName()) ? vo.getSubCompName() : mtb.getSubCompName());
			mtb.setPackageId(!isEmptyOrNull(vo.getPackageId()) ? vo.getPackageId() : mtb.getPackageId());
			mtb.setDisabled(vo.getDisabled() != null ? vo.getDisabled() : mtb.getDisabled());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = subComponentMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "Menu not exist");
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByUid(String subComponentUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		subComponentMtbDao.deleteByUid(subComponentUid);

		log.info(className + methodName + END);
	}

	@Override
	public List<SubComponentVO> findAllByComponentUid(String compUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> voList = new ArrayList<>();
		List<SubComponentMtb> subComponentMtbs = subComponentMtbDao.findAllByCompUid(compUid);

		for (SubComponentMtb mtb : subComponentMtbs) {
			SubComponentVO vo = new SubComponentVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public List<SubComponentVO> findAllByComponentUidAndPackageId(String compUid, String packageId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> voList = new ArrayList<>();
		List<SubComponentMtb> subComponentMtbs = subComponentMtbDao.findAllByCompUid(compUid);

		for (SubComponentMtb mtb : subComponentMtbs) {
			if (!isEmptyOrNull(packageId) && (mtb.getPackageId().equalsIgnoreCase(COMMON)
					|| mtb.getPackageId().equalsIgnoreCase(packageId))) {
				SubComponentVO vo = new SubComponentVO();
				BeanUtils.copyProperties(mtb, vo);
				voList.add(vo);
			}
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public List<SubComponentVO> findAllByComponentId(String compId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<SubComponentVO> voList = new ArrayList<>();
		List<SubComponentMtb> subComponentMtbs = subComponentMtbDao.findAllByCompId(compId);

		for (SubComponentMtb mtb : subComponentMtbs) {
			SubComponentVO vo = new SubComponentVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}
}
