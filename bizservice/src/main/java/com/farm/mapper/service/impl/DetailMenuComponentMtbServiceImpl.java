package com.farm.mapper.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.DetailMenuComponentId;
import com.farm.factory.entity.DetailMenuComponentMtb;
import com.farm.factory.manage.dao.DetailMenuComponentMtbDao;
import com.farm.mapper.service.DetailMenuComponentMtbService;
import com.farm.mapper.vo.DetailMenuComponentVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DetailMenuComponentMtbServiceImpl extends CommonUtil implements DetailMenuComponentMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	DetailMenuComponentMtbDao detailMenuComponentMtbDao;

	@Override
	public List<DetailMenuComponentVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<DetailMenuComponentVO> voList = new ArrayList<>();
		List<DetailMenuComponentMtb> mtbList = detailMenuComponentMtbDao.findAll();

		for (DetailMenuComponentMtb mtb : mtbList) {
			DetailMenuComponentVO vo = new DetailMenuComponentVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public DetailMenuComponentVO findByUId(String detailMenuUid, String compUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuComponentVO vo = new DetailMenuComponentVO();
		DetailMenuComponentMtb mtb = detailMenuComponentMtbDao.findById(detailMenuUid, compUid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public DetailMenuComponentVO save(DetailMenuComponentVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		DetailMenuComponentMtb mtb = new DetailMenuComponentMtb();
		BeanUtils.copyProperties(vo, mtb);

		detailMenuComponentMtbDao.save(mtb);

		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void updateDetailMenuAndComponentMapping(String detailMenuUid, List<DetailMenuComponentVO> vos) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		if (null != vos && !vos.isEmpty()) {
			detailMenuComponentMtbDao.deleteByDetailMenuUid(detailMenuUid);

			for (DetailMenuComponentVO vo : vos) {

				DetailMenuComponentMtb mtb = new DetailMenuComponentMtb();
				DetailMenuComponentId id = DetailMenuComponentId.builder().detailMenuUid(detailMenuUid)
						.compUid(vo.getId().getCompUid()).build();
				mtb.setId(id);
				mtb.setPriority(vo.getPriority());
				mtb.setRequired(vo.getRequired());
				mtb.setDisabled(vo.getDisabled());
				detailMenuComponentMtbDao.save(mtb);
			}
		}
		log.info(className + methodName + END);
	}

	@Override
	public void deleteByDetailMenuUid(String detailMenuUid) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		detailMenuComponentMtbDao.deleteByDetailMenuUid(detailMenuUid);

		log.info(className + methodName + END);

	}

}
