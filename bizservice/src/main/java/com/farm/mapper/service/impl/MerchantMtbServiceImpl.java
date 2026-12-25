package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.MerchantMtb;
import com.farm.factory.entity.PackageMtb;
import com.farm.factory.manage.dao.MerchantMtbDao;
import com.farm.factory.manage.dao.PackageMtbDao;
import com.farm.mapper.service.MerchantMtbService;
import com.farm.mapper.vo.MerchantVO;
import com.farm.mapper.vo.PackageVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MerchantMtbServiceImpl extends CommonUtil implements MerchantMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	MerchantMtbDao merchantMtbDao;

	@Autowired
	PackageMtbDao packageMtbDao;

	@Override
	@Cacheable(value = "MerchantVO")
	public List<MerchantVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MerchantVO> voList = new ArrayList<>();
		List<MerchantMtb> mtbList = merchantMtbDao.findAll();

		for (MerchantMtb mtb : mtbList) {
			if (mtb.getStatus() == null || mtb.getStatus()) {
				MerchantVO vo = new MerchantVO();
				BeanUtils.copyProperties(mtb, vo);
				voList.add(vo);
			}
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public MerchantVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO vo = new MerchantVO();
		MerchantMtb mtb = merchantMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(uid, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public MerchantVO findByMerchantId(String mid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO vo = new MerchantVO();
		MerchantMtb mtb = merchantMtbDao.findByMerchantId(mid.toUpperCase());
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(mtb.getMerchantUid(), vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public MerchantVO save(MerchantVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantMtb mtb = new MerchantMtb();
		BeanUtils.copyProperties(vo, mtb);

		mtb.setMerchantUid(null);
		mtb.setMerchantId(vo.getMerchantId().toUpperCase());
		mtb.setStatus(true);
		mtb.setLastAction(INSERT); // I-Insert
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setCreatedDate(new Timestamp(new Date().getTime()));

		mtb = merchantMtbDao.save(mtb);
		BeanUtils.copyProperties(mtb, vo);
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public MerchantVO updateByUid(String merchantUid, MerchantVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantMtb mtb = merchantMtbDao.findByUId(merchantUid);
		if (mtb != null) {
			mtb.setMerchantId(!isEmptyOrNull(vo.getMerchantId()) ? vo.getMerchantId() : mtb.getMerchantId());
			mtb.setMerchantName(!isEmptyOrNull(vo.getMerchantName()) ? vo.getMerchantName() : mtb.getMerchantName());
			mtb.setOrgName(!isEmptyOrNull(vo.getOrgName()) ? vo.getOrgName() : mtb.getOrgName());
			mtb.setLanguage(!isEmptyOrNull(vo.getLanguage()) ? vo.getLanguage() : mtb.getLanguage());
			mtb.setDateFormat(!isEmptyOrNull(vo.getDateFormat()) ? vo.getDateFormat() : mtb.getDateFormat());
			mtb.setTimeFormat(!isEmptyOrNull(vo.getTimeFormat()) ? vo.getTimeFormat() : mtb.getTimeFormat());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setLogo(vo.getLogo() != null ? vo.getLogo() : mtb.getLogo());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setThemeId(!isEmptyOrNull(vo.getThemeId()) ? vo.getThemeId() : mtb.getThemeId());
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = merchantMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "Merchant not exist");
		}
		log.info(className + methodName + END);

		return vo;
	}

	@Override
	public void deleteByUid(String merchantUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		merchantMtbDao.deleteByUid(merchantUid);

		log.info(className + methodName + END);
	}

	@Override
	public List<MerchantVO> findAllByPackageUid(String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MerchantVO> voList = new ArrayList<>();
		List<MerchantMtb> merchantMtbs = merchantMtbDao.findAllByPackageUid(packageUid);

		for (MerchantMtb mtb : merchantMtbs) {
			MerchantVO vo = new MerchantVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public MerchantVO updateMerchantAndPackageMapping(String merchantUid, List<String> packages) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		MerchantVO vo = new MerchantVO();
		MerchantMtb merchantMtb = merchantMtbDao.findByUId(merchantUid);

		if (null != merchantMtb && !packages.isEmpty()) {
			merchantMtb.setPackageMtbs(new HashSet<>());
			merchantMtb = merchantMtbDao.save(merchantMtb);

			for (String packageUid : packages) {
				merchantMtb.getPackageMtbs().add(packageMtbDao.findByUId(packageUid));
			}
			merchantMtb = merchantMtbDao.save(merchantMtb);
			BeanUtils.copyProperties(merchantMtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	/**
	 * To get PackageMtb List mapped By MerchantMtb
	 */
	private void getMappingList(String uid, MerchantVO merchantVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		merchantVO.setPackageVOs(new HashSet<>());
		List<PackageMtb> packageMtbs = packageMtbDao.findAllByMerchantUid(uid);

		for (PackageMtb mtb : packageMtbs) {
			PackageVO packageVO = new PackageVO();
			BeanUtils.copyProperties(mtb, packageVO);
			merchantVO.getPackageVOs().add(packageVO);
		}
		log.info(className + methodName + END);
	}

}
