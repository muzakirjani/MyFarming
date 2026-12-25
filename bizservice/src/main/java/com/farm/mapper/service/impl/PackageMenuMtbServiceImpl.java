package com.farm.mapper.service.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.PackageMenuId;
import com.farm.factory.entity.PackageMenuMtb;
import com.farm.factory.manage.dao.PackageMenuMtbDao;
import com.farm.mapper.service.PackageMenuMtbService;
import com.farm.mapper.vo.PackageMenuVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PackageMenuMtbServiceImpl extends CommonUtil implements PackageMenuMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	PackageMenuMtbDao packageMenuMtbDao;

	@Override
	public List<PackageMenuVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<PackageMenuVO> voList = new ArrayList<>();
		List<PackageMenuMtb> mtbList = packageMenuMtbDao.findAll();

		for (PackageMenuMtb mtb : mtbList) {
			PackageMenuVO vo = new PackageMenuVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public PackageMenuVO findByUId(String packageUid, String compUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageMenuVO vo = new PackageMenuVO();
		PackageMenuMtb mtb = packageMenuMtbDao.findById(packageUid, compUid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public PackageMenuVO save(PackageMenuVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageMenuMtb mtb = new PackageMenuMtb();
		BeanUtils.copyProperties(vo, mtb);

		packageMenuMtbDao.save(mtb);

		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByPackageUid(String packageUid) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		packageMenuMtbDao.deleteByPackageUid(packageUid);

		log.info(className + methodName + END);
	}

	@Override
	public void updatePackageAndMenuMapping(String packageUid, LinkedHashMap<String, Integer> menus) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		packageMenuMtbDao.deleteByPackageUid(packageUid);

		for (Map.Entry<String, Integer> entry : menus.entrySet()) {

			PackageMenuMtb mtb = new PackageMenuMtb();
			PackageMenuId id = PackageMenuId.builder().packageUid(packageUid).menuUid(entry.getKey()).build();
			mtb.setId(id);
			mtb.setPriority(entry.getValue());
			packageMenuMtbDao.save(mtb);
		}

		log.info(className + methodName + END);
	}

}
