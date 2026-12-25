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
import com.farm.mapper.service.ComponentMtbService;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.SubComponentVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ComponentMtbServiceImpl extends CommonUtil implements ComponentMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	ComponentMtbDao componentMtbDao;

	@Autowired
	SubComponentMtbDao subComponentMtbDao;

	@Override
	public List<ComponentVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<ComponentVO> voList = new ArrayList<>();
		List<ComponentMtb> mtbList = componentMtbDao.findAll();

		for (ComponentMtb mtb : mtbList) {
			ComponentVO vo = new ComponentVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public ComponentVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		ComponentVO vo = new ComponentVO();
		ComponentMtb mtb = componentMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(uid, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public ComponentVO save(ComponentVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		ComponentMtb mtb = new ComponentMtb();
		BeanUtils.copyProperties(vo, mtb);

		mtb.setCompUid(null);
		mtb.setStatus(true);
		mtb.setLastAction(INSERT); // I-Insert
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setCreatedDate(new Timestamp(new Date().getTime()));

		mtb = componentMtbDao.save(mtb);
		BeanUtils.copyProperties(mtb, vo);
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public ComponentVO updateByUid(String componentUid, ComponentVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		ComponentMtb mtb = componentMtbDao.findByUId(componentUid);

		if (null != mtb) {
			mtb.setCompId(!isEmptyOrNull(vo.getCompId()) ? vo.getCompId() : mtb.getCompId());
			mtb.setCompName(!isEmptyOrNull(vo.getCompName()) ? vo.getCompName() : mtb.getCompName());
			mtb.setCompType(!isEmptyOrNull(vo.getCompType()) ? vo.getCompType() : mtb.getCompType());
			mtb.setRequired(vo.getRequired() != null ? vo.getRequired() : mtb.getRequired());
			mtb.setDisabled(vo.getDisabled() != null ? vo.getDisabled() : mtb.getDisabled());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setRegex(!isEmptyOrNull(vo.getRegex()) ? vo.getRegex() : mtb.getRegex());
			mtb.setHint(!isEmptyOrNull(vo.getHint()) ? vo.getHint() : mtb.getHint());
			mtb.setPlaceHolder(!isEmptyOrNull(vo.getPlaceHolder()) ? vo.getPlaceHolder() : mtb.getPlaceHolder());
			mtb.setMinlength(!isEmptyOrNull(vo.getMinlength()) ? vo.getMinlength() : mtb.getMinlength());
			mtb.setMaxlength(!isEmptyOrNull(vo.getMaxlength()) ? vo.getMaxlength() : mtb.getMaxlength());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = componentMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "Component not exist");
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByUid(String componentUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		componentMtbDao.deleteByUid(componentUid);

		log.info(className + methodName + END);
	}

	/**
	 * To get PackageMtb List mapped By MerchantMtb
	 */
	private void getMappingList(String uid, ComponentVO componentVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		componentVO.setSubComponentVOs(new ArrayList<>());
		List<SubComponentMtb> subComponentMtbs = subComponentMtbDao.findAllByCompUid(uid);

		for (SubComponentMtb mtb : subComponentMtbs) {
			SubComponentVO subComponentVO = new SubComponentVO();
			BeanUtils.copyProperties(mtb, subComponentVO);
			componentVO.getSubComponentVOs().add(subComponentVO);
		}
		log.info(className + methodName + END);
	}

	@Override
	public List<ComponentVO> findAllByDetailMenuUid(String detailMenuUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<ComponentVO> voList = new ArrayList<>();
		List<Object[]> componentMtbs = componentMtbDao.findAllByDetailMenuUid(detailMenuUid);
		System.out.println("detailMenuUid: " + detailMenuUid);
		for (Object[] row : componentMtbs) {

			ComponentVO vo = new ComponentVO();
			// This order is as per the query fetching
			vo.setCompUid((String) row[0]);
			vo.setCompId((String) row[1]);
			vo.setCompName((String) row[2]);
			vo.setToolTip((String) row[3]);
			vo.setCompType((String) row[4]);
			vo.setActionType((String) row[5]);
			vo.setAction((String) row[6]);
			vo.setLogoPath((String) row[7]);
			vo.setStatus((Boolean) row[8]);
			vo.setLastAction((String) row[9]);
			vo.setRemarks((String) row[10]);
			vo.setRegex((String) row[11]);
			vo.setValue((String) row[12]);
			vo.setHint((String) row[13]);
			vo.setPlaceHolder((String) row[14]);
			vo.setMinlength((String) row[15]);
			vo.setMaxlength((String) row[16]);
			vo.setCreatedBy((String) row[17]);
			vo.setCreatedDate((Timestamp) row[18]);
			vo.setModifiedBy((String) row[19]);
			vo.setModifiedDate((Timestamp) row[20]);
			vo.setPriority((Integer) row[21]);
			vo.setRequired((Boolean) row[22]);
			vo.setDisabled((Boolean) row[23]);

			System.out.println(
					"CompId: " + vo.getCompId() + " required: " + vo.getRequired() + " priority: " + vo.getPriority());
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}
}
