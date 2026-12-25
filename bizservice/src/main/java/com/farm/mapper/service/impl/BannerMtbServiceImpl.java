package com.farm.mapper.service.impl;

import java.io.UnsupportedEncodingException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.BannerMtb;
import com.farm.factory.manage.dao.BannerMtbDao;
import com.farm.mapper.service.BannerMtbService;
import com.farm.mapper.vo.BannerVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BannerMtbServiceImpl extends CommonUtil implements BannerMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	BannerMtbDao bannerMtbDao;

	@Override
	public List<BannerVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<BannerVO> voList = new ArrayList<>();
		try {
			List<BannerMtb> mtbList = bannerMtbDao.findAll();

			for (BannerMtb mtb : mtbList) {
				BannerVO vo = new BannerVO();
				BeanUtils.copyProperties(mtb, vo);
				setBannerVO(mtb, vo);
				voList.add(vo);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public BannerVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerVO vo = new BannerVO();
		try {
			BannerMtb mtb = bannerMtbDao.findByUId(uid);
			if (null != mtb) {
				BeanUtils.copyProperties(mtb, vo);
				setBannerVO(mtb, vo);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public BannerVO findByBannerId(String bannerId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerVO vo = new BannerVO();
		try {
			BannerMtb mtb = bannerMtbDao.findByBannerId(bannerId);
			if (null != mtb) {
				BeanUtils.copyProperties(mtb, vo);
				setBannerVO(mtb, vo);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public BannerVO save(BannerVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerMtb mtb = new BannerMtb();
		BeanUtils.copyProperties(vo, mtb);

		mtb.setBannerUid(null);
		mtb.setFromDate(!isEmptyOrNull(vo.getFromDate()) ? getStringToDate(vo.getFromDate(), DATE_FORMAT_DD_MM_YYYY)
				: mtb.getFromDate());
		mtb.setToDate(!isEmptyOrNull(vo.getToDate()) ? getStringToDate(vo.getToDate(), DATE_FORMAT_DD_MM_YYYY)
				: mtb.getToDate());
		mtb.setStatus(true);
		mtb.setLastAction(INSERT); // I-Insert
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setCreatedDate(new Timestamp(new Date().getTime()));

		mtb = bannerMtbDao.save(mtb);
		BeanUtils.copyProperties(mtb, vo);
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public BannerVO updateByUid(String bannerUid, BannerVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		BannerMtb mtb = bannerMtbDao.findByUId(bannerUid);

		if (null != mtb) {
			mtb.setBannerId(!isEmptyOrNull(vo.getBannerId()) ? vo.getBannerId() : mtb.getBannerId());
			mtb.setDescription(!isEmptyOrNull(vo.getDescription()) ? vo.getDescription() : mtb.getDescription());
			mtb.setBannerType(!isEmptyOrNull(vo.getBannerType()) ? vo.getBannerType() : mtb.getBannerType());
			mtb.setDeviceType(!isEmptyOrNull(vo.getDeviceType()) ? vo.getDeviceType() : mtb.getDeviceType());
			mtb.setRequired(vo.getRequired() != null ? vo.getRequired() : mtb.getRequired());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setFromDate(!isEmptyOrNull(vo.getFromDate()) ? getStringToDate(vo.getFromDate(), DATE_FORMAT_DD_MM_YYYY)
					: mtb.getFromDate());
			mtb.setToDate(!isEmptyOrNull(vo.getToDate()) ? getStringToDate(vo.getToDate(), DATE_FORMAT_DD_MM_YYYY)
					: mtb.getToDate());
			mtb.setLogo(!isEmptyOrNull(vo.getLogo()) ? vo.getLogo() : mtb.getLogo());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = bannerMtbDao.save(mtb);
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

		bannerMtbDao.deleteByUid(componentUid);

		log.info(className + methodName + END);
	}

	private void setBannerVO(BannerMtb bannerMtb, BannerVO bannerVO) throws ParseException {

		if (bannerMtb != null && bannerVO != null) {
			bannerVO.setFromDate(getDateToString(bannerMtb.getFromDate(), DATE_FORMAT_DD_MM_YYYY));
			bannerVO.setToDate(getDateToString(bannerMtb.getToDate(), DATE_FORMAT_DD_MM_YYYY));

			byte[] base64decodedBytes = Base64.getDecoder().decode(bannerVO.getLogo());
			try {
				bannerVO.setLogo(new String(base64decodedBytes, "utf-8"));

				// print the decoded string
				System.out.println("Original String: " + new String(base64decodedBytes, "utf-8"));
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}

		}
	}

	@Override
	public List<BannerVO> findAllByBannerType(String bannerType) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<BannerVO> voList = new ArrayList<>();
		try {
			List<BannerMtb> mtbList = bannerMtbDao.findAllByBannerType(bannerType, true);
			log.info(className + methodName + "LIST SIZE=> " + mtbList.size());
			for (BannerMtb mtb : mtbList) {
				BannerVO vo = new BannerVO();
				BeanUtils.copyProperties(mtb, vo);
				setBannerVO(mtb, vo);
				voList.add(vo);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		log.info(className + methodName + END);
		return voList;
	}

}
