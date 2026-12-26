package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.AnimalMtb;
import com.farm.factory.entity.MerchantMtb;
import com.farm.factory.entity.PackageMtb;
import com.farm.factory.manage.dao.AnimalMtbDao;
import com.farm.factory.manage.dao.MerchantMtbDao;
import com.farm.factory.manage.dao.PackageMtbDao;
import com.farm.mapper.service.AnimalMtbService;
import com.farm.mapper.vo.AnimalVO;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AnimalMtbServiceImpl extends CommonUtil implements AnimalMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "] ";

	@Autowired
	ObjectMapper mapper;

	@Autowired
	AnimalMtbDao animalMtbDao;

	@Autowired
	MerchantMtbDao merchantMtbDao;

	@Autowired
	PackageMtbDao packageMtbDao;

	@Override
	public List<AnimalVO> findAll() {
		List<AnimalVO> voList = new ArrayList<>();
		List<AnimalMtb> mtbList = animalMtbDao.findAll();

		for (AnimalMtb mtb : mtbList) {
			if (mtb.getStatus()) {
				AnimalVO vo = new AnimalVO();
				BeanUtils.copyProperties(mtb, vo);
				vo.setMerchantUid(mtb.getMerchantMtb().getMerchantUid());
				vo.setPackageUid(mtb.getPackageMtb().getPackageUid());
				voList.add(vo);
			}
		}
		return voList;
	}

	@Override
	public AnimalVO findByUid(String uid) {
		AnimalVO vo = new AnimalVO();
		try {
			AnimalMtb mtb = animalMtbDao.findByUid(uid);
			if (null != mtb) {
				BeanUtils.copyProperties(mtb, vo);
				setAnimalVO1(mtb, vo);

				System.out.println(vo.getDateOfBirth());
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return vo;
	}

	@Override
	public AnimalVO findByAnimalId(String merchantUid, String packageUid, String animalId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO vo = null;
		try {
			AnimalMtb mtb = animalMtbDao.findByAnimalId(merchantUid, packageUid, animalId.toUpperCase(Locale.ROOT));
			if (null != mtb) {
				vo = new AnimalVO();
				BeanUtils.copyProperties(mtb, vo);
				setAnimalVO(mtb, vo);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public AnimalVO findByAnimalUid(String merchantUid, String packageUid, String animalUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalVO vo = null;
		try {
			AnimalMtb mtb = animalMtbDao.findByAnimalUid(merchantUid, packageUid, animalUid);
			if (null != mtb) {
				vo = new AnimalVO();
				BeanUtils.copyProperties(mtb, vo);
				setAnimalVO(mtb, vo);
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public AnimalVO save(AnimalVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);
		if (vo == null || isEmptyOrNull(vo.getAnimalId()) || isEmptyOrNull(vo.getMerchantUid())
				|| isEmptyOrNull(vo.getPackageUid())) {
			throw new IllegalArgumentException("Animal ID, merchant, and package are required.");
		}

		MerchantMtb merchantMtb = merchantMtbDao.findByUId(vo.getMerchantUid());
		PackageMtb packageMtb = packageMtbDao.findByUId(vo.getPackageUid());
		if (merchantMtb == null || packageMtb == null
				|| !merchantMtbDao.hasActivePackage(vo.getMerchantUid(), vo.getPackageUid())) {
			throw new IllegalArgumentException("The selected merchant is not subscribed to this package.");
		}
		if (findByAnimalId(vo.getMerchantUid(), vo.getPackageUid(), vo.getAnimalId()) != null) {
			throw new IllegalArgumentException("Animal ID already exists in this package.");
		}

		AnimalMtb mtb = new AnimalMtb();
		BeanUtils.copyProperties(vo, mtb);
		mtb.setMerchantMtb(merchantMtb);
		mtb.setPackageMtb(packageMtb);
		mtb.setAnimalUid(null);
		mtb.setAnimalId(vo.getAnimalId().toUpperCase(Locale.ROOT));
		mtb.setDateOfBirth(!isEmptyOrNull(vo.getDateOfBirth())
				? getStringToDate(vo.getDateOfBirth(), DATE_FORMAT_YYYY_MM_DD)
				: null);
		mtb.setDateOfExpiry(!isEmptyOrNull(vo.getDateOfExpiry())
				? getStringToDate(vo.getDateOfExpiry(), DATE_FORMAT_YYYY_MM_DD)
				: null);
		mtb.setDateOfSale(!isEmptyOrNull(vo.getDateOfSale())
				? getStringToDate(vo.getDateOfSale(), DATE_FORMAT_YYYY_MM_DD)
				: null);
		mtb.setStatus(true);
		mtb.setLastAction(INSERT);
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
		Timestamp now = new Timestamp(new Date().getTime());
		mtb.setCreatedDate(now);
		mtb.setModifiedDate(now);
		mtb.setAction(EMPTY);
		mtb.setLogoPath(EMPTY);
		BeanUtils.copyProperties(animalMtbDao.save(mtb), vo);
		log.info(className + methodName + END);

		return vo;
	}

	@Override
	public AnimalVO updateByUid(String animalUid, AnimalVO vo) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalMtb mtb = animalMtbDao.findByUid(animalUid);
		return updateAnimal(mtb, vo, methodName);
	}

	@Override
	public AnimalVO updateByAnimalUid(String merchantUid, String packageUid, String animalUid, AnimalVO vo) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		AnimalMtb mtb = animalMtbDao.findByAnimalUid(merchantUid, packageUid, animalUid);
		return updateAnimal(mtb, vo, methodName);
	}

	private AnimalVO updateAnimal(AnimalMtb mtb, AnimalVO vo, String methodName) {
		if (mtb == null) {
			return null;
		}
		try {
			mtb.setBatchNo(!isEmptyOrNull(vo.getBatchNo()) ? vo.getBatchNo() : mtb.getBatchNo());
			mtb.setDescription(!isEmptyOrNull(vo.getDescription()) ? vo.getDescription() : mtb.getDescription());
			mtb.setBreedType(!isEmptyOrNull(vo.getBreedType()) ? vo.getBreedType() : mtb.getBreedType());
			mtb.setGender(vo.getGender() != null ? vo.getGender() : mtb.getGender());
			mtb.setColor(!isEmptyOrNull(vo.getColor()) ? vo.getColor() : mtb.getColor());
			mtb.setParentId(!isEmptyOrNull(vo.getParentId()) ? vo.getParentId() : mtb.getParentId());
			mtb.setBloodGroup(!isEmptyOrNull(vo.getBloodGroup()) ? vo.getBloodGroup() : mtb.getBloodGroup());
			mtb.setDateOfBirth(!isEmptyOrNull(vo.getDateOfBirth())
					? getStringToDate(vo.getDateOfBirth(), DATE_FORMAT_YYYY_MM_DD)
					: mtb.getDateOfBirth());
			mtb.setDateOfExpiry(!isEmptyOrNull(vo.getDateOfExpiry())
					? getStringToDate(vo.getDateOfExpiry(), DATE_FORMAT_YYYY_MM_DD)
					: mtb.getDateOfExpiry());
			mtb.setDateOfSale(!isEmptyOrNull(vo.getDateOfSale())
					? getStringToDate(vo.getDateOfSale(), DATE_FORMAT_YYYY_MM_DD)
					: mtb.getDateOfSale());
			mtb.setSalePrice(vo.getSalePrice() != null ? vo.getSalePrice() : mtb.getSalePrice());
			mtb.setLastWeight(vo.getLastWeight() != null ? vo.getLastWeight() : mtb.getLastWeight());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setLogo(vo.getLogo() != null ? vo.getLogo() : mtb.getLogo());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE);
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = animalMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} catch (RuntimeException e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
			throw e;
		}
		log.info(className + methodName + END);

		return vo;
	}

	@Override
	public void deleteByUid(String animalUid) {
		animalMtbDao.deleteByUid(animalUid);

	}

	@Override
	public boolean softDeleteByAnimalUid(String merchantUid, String packageUid, String animalUid) {
		AnimalMtb animal = animalMtbDao.findByAnimalUid(merchantUid, packageUid, animalUid);
		if (animal == null) {
			return false;
		}
		animal.setStatus(false);
		animal.setLastAction(DELETE);
		animal.setModifiedBy(SYSTEM);
		animal.setModifiedDate(new Timestamp(new Date().getTime()));
		animalMtbDao.save(animal);
		return true;
	}

	@Override
	public List<AnimalVO> findAllByMerchantUidAndPackageUid(String merchantUid, String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<AnimalVO> voList = new ArrayList<>();
		List<AnimalMtb> animalMtbs = animalMtbDao.findAllByMerchantUidAndPackageUid(merchantUid, packageUid);
		try {
			System.out.println("List:" + animalMtbs);
			for (AnimalMtb mtb : animalMtbs) {
				if (mtb.getStatus()) {
					AnimalVO vo = new AnimalVO();
					BeanUtils.copyProperties(mtb, vo);

					setAnimalVO(mtb, vo);

					voList.add(vo);
				}
			}
		} catch (ParseException e) {
			log.error(className + methodName + EXCEPTION + e.getMessage());
		}
		log.info(className + methodName + END);

		return voList;
	}

	private void setAnimalVO(AnimalMtb mtb, AnimalVO vo) throws ParseException {
		vo.setDateOfBirth(getDateToString(mtb.getDateOfBirth(), DATE_FORMAT_DD_MM_YYYY));
		vo.setDateOfExpiry(getDateToString(mtb.getDateOfExpiry(), DATE_FORMAT_DD_MM_YYYY));
		vo.setDateOfSale(getDateToString(mtb.getDateOfSale(), DATE_FORMAT_DD_MM_YYYY));
		vo.setSalePrice(mtb.getSalePrice() == null ? 0.0 : mtb.getSalePrice());
		vo.setLastWeight(mtb.getLastWeight() == null ? 0.0 : mtb.getLastWeight());
		vo.setPackageUid(mtb.getPackageMtb().getPackageName());
		vo.setParentId(mtb.getParentId() == null ? EMPTY : mtb.getParentId());
	}

	private void setAnimalVO1(AnimalMtb mtb, AnimalVO vo) throws ParseException {
		vo.setDateOfBirth(getDateToString(mtb.getDateOfBirth(), DATE_FORMAT_YYYY_MM_DD));
		vo.setDateOfExpiry(getDateToString(mtb.getDateOfExpiry(), DATE_FORMAT_YYYY_MM_DD));
		vo.setDateOfSale(getDateToString(mtb.getDateOfSale(), DATE_FORMAT_YYYY_MM_DD));
		vo.setSalePrice(mtb.getSalePrice() == null ? 0.0 : mtb.getSalePrice());
		vo.setLastWeight(mtb.getLastWeight() == null ? 0.0 : mtb.getLastWeight());
		vo.setPackageUid(mtb.getPackageMtb().getPackageName());
		vo.setParentId(mtb.getParentId() == null ? EMPTY : mtb.getParentId());
	}

	@Override
	public List<Map<String, String>> getSearchList(LinkedHashMap<String, String> compMap, String ignoreFields,
			String menuUidEnc, String subMenuId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<Map<String, String>> mapList = new ArrayList<>();
		try {
			List<AnimalMtb> list = animalMtbDao.getSearchList(compMap, ignoreFields);
			System.out.println("list::: " + list.size());

			for (AnimalMtb animalMtb : list) {
				if (animalMtb.getStatus()) {
					AnimalVO vo1 = new AnimalVO();
					BeanUtils.copyProperties(animalMtb, vo1);
					vo1.setAction(
							menuUidEnc + DOUBLE_UNDER_SQUARE + subMenuId + DOUBLE_UNDER_SQUARE + vo1.getAnimalUid());
					vo1.setLogoPath1(vo1.getLogoPath().replace(ZERO, ONE));
					setAnimalVO(animalMtb, vo1);
					mapList.add(CommonUtil.printFieldNamesAndValues(vo1));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error(className + methodName + EXCEPTION + e.getMessage());
		}
		log.info(className + methodName + END);

		return mapList;
	}
}
