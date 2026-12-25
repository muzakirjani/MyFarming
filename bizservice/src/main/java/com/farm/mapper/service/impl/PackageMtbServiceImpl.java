package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.MenuMtb;
import com.farm.factory.entity.MerchantMtb;
import com.farm.factory.entity.PackageMtb;
import com.farm.factory.manage.dao.MenuMtbDao;
import com.farm.factory.manage.dao.MerchantMtbDao;
import com.farm.factory.manage.dao.PackageMtbDao;
import com.farm.mapper.service.PackageMtbService;
import com.farm.mapper.vo.MenuVO;
import com.farm.mapper.vo.MerchantVO;
import com.farm.mapper.vo.PackageVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PackageMtbServiceImpl extends CommonUtil implements PackageMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "]";

	@Autowired
	PackageMtbDao packageMtbDao;

	@Autowired
	private MerchantMtbDao merchantMtbDao;

	@Autowired
	private MenuMtbDao menuMtbDao;
	
	@Value("${farm.secret.key}")
	private String secretKey;

	@Override
	public List<PackageVO> findAll() {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<PackageVO> voList = new ArrayList<>();
		List<PackageMtb> mtbList = packageMtbDao.findAll();

		for (PackageMtb mtb : mtbList) {
			PackageVO vo = new PackageVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public PackageVO findByUId(String uid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = new PackageVO();
		PackageMtb mtb = packageMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			// getMerchantMappingList(uid, vo);
			getMenuMappingList(uid, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public PackageVO findByPackageId(String mid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = new PackageVO();
		PackageMtb mtb = packageMtbDao.findByPackageId(mid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMerchantMappingList(mtb.getPackageUid(), vo);
			// getMenuMappingList(mtb.getPackageUid(), vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public PackageVO save(PackageVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageMtb mtb = new PackageMtb();
		BeanUtils.copyProperties(vo, mtb);

		mtb.setPackageUid(null);
		mtb.setPackageId(vo.getPackageId().toUpperCase());
		mtb.setStatus(true);
		mtb.setLastAction(INSERT); // I-Insert
		mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
		mtb.setCreatedDate(new Timestamp(new Date().getTime()));

		mtb = packageMtbDao.save(mtb);
		BeanUtils.copyProperties(mtb, vo);

		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public PackageVO updateByUid(String packageUid, PackageVO vo) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageMtb mtb = packageMtbDao.findByUId(packageUid);
		if (mtb != null) {
			mtb.setPackageId(!isEmptyOrNull(vo.getPackageId()) ? vo.getPackageId() : mtb.getPackageId());
			mtb.setPackageName(!isEmptyOrNull(vo.getPackageName()) ? vo.getPackageName() : mtb.getPackageName());
			mtb.setPackageDesc(!isEmptyOrNull(vo.getPackageDesc()) ? vo.getPackageDesc() : mtb.getPackageDesc());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setLogo(vo.getLogo() != null ? vo.getLogo() : mtb.getLogo());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = packageMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		} else {
			log.info(className + "Package not exist");
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public void deleteByUid(String packageUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		packageMtbDao.deleteByUid(packageUid);

		log.info(className + methodName + END);
	}

	@Override
	public List<PackageVO> findAllByMerchantUid(String merchantUid) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<PackageVO> voList = new ArrayList<>();
		List<PackageMtb> packageMtbs = packageMtbDao.findAllByMerchantUid(merchantUid);

		System.out.println("List:" + packageMtbs);
		for (PackageMtb mtb : packageMtbs) {
			if (mtb.getStatus() == null || mtb.getStatus()) {
				PackageVO vo = new PackageVO();
				BeanUtils.copyProperties(mtb, vo);
				voList.add(vo);
			}
		}
		log.info(className + methodName + END);
		return voList;
	}

	@Override
	public PackageVO updatePackageAndMenuMapping(String packageUid, List<String> menus) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = new PackageVO();
		PackageMtb packageMtb = packageMtbDao.findByUId(packageUid);

		if (null != packageMtb && !menus.isEmpty()) {
			packageMtb.setMenuMtbs(new HashSet<>());
			packageMtb = packageMtbDao.save(packageMtb);

			for (String menuUid : menus) {
				packageMtb.getMenuMtbs().add(menuMtbDao.findByUId(menuUid));
			}
			packageMtb = packageMtbDao.save(packageMtb);
			BeanUtils.copyProperties(packageMtb, vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	/**
	 * To get MerchantMtb List mapped By PackageMtb
	 */
	private void getMerchantMappingList(String uid, PackageVO packageVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		packageVO.setMerchantVOs(new HashSet<>());
		List<MerchantMtb> merchantMtbs = merchantMtbDao.findAllByPackageUid(uid);

		for (MerchantMtb mtb : merchantMtbs) {
			MerchantVO merchantVO = new MerchantVO();
			BeanUtils.copyProperties(mtb, merchantVO);
			packageVO.getMerchantVOs().add(merchantVO);
		}
		log.info(className + methodName + END);

	}

	/**
	 * To get MenuMtb List mapped By PackageMtb
	 */
	private void getMenuMappingList(String uid, PackageVO packageVO) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		List<MenuMtb> menuMtbs = menuMtbDao.findAllByPackageUid(uid);

		for (MenuMtb mtb : menuMtbs) {
			MenuVO menuVO = new MenuVO();
			BeanUtils.copyProperties(mtb, menuVO);
			packageVO.getMenuVOs().add(menuVO);
		}
		log.info(className + methodName + END);

	}

	@Override
	@Cacheable(value="SubMenuMtb", key="#menuUid")
	public void addServicesToCache(String packageUid) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);
		
		
		
		log.info(className + methodName + END);
	}

	@Override
	@Cacheable(value = "PackageVO", key = "#packageUid")
	public PackageVO getServicesFromCacheByUId(String packageUid) {
		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		PackageVO vo = findByUId(packageUid);

		for (MenuVO menuVO : vo.getMenuVOs()) {

			if (!menuVO.getMenuId().equalsIgnoreCase("HOME")) {
				String param0 = CommonUtil.getEncryptedData(menuVO.getMenuUid(), secretKey);
				String param1 = CommonUtil.getEncryptedData(menuVO.getMenuId() + "_SUMMARY", secretKey);
				String action = MessageFormat.format(menuVO.getAction(), param0, param1, "00");
				menuVO.setAction(action);
				menuVO.setLogoPath1(menuVO.getLogoPath().replace(ZERO, ONE));
			}
		}

		log.info(className + methodName + END);
		return vo;
	}

}
