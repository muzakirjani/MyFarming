package com.farm.mapper.service.impl;

import java.sql.Timestamp;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.farm.common.CommonUtil;
import com.farm.factory.entity.DetailMenuMtb;
import com.farm.factory.entity.MenuMtb;
import com.farm.factory.entity.SubMenuMtb;
import com.farm.factory.manage.dao.DetailMenuMtbDao;
import com.farm.factory.manage.dao.MenuMtbDao;
import com.farm.factory.manage.dao.SubMenuMtbDao;
import com.farm.mapper.service.ComponentMtbService;
import com.farm.mapper.service.DetailMenuMtbService;
import com.farm.mapper.service.SubComponentMtbService;
import com.farm.mapper.service.SubMenuMtbService;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.DetailMenuVO;
import com.farm.mapper.vo.SubComponentVO;
import com.farm.mapper.vo.SubMenuVO;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SubMenuMtbServiceImpl extends CommonUtil implements SubMenuMtbService {

	private final String className = "[" + this.getClass().getSimpleName() + "] ";

	@Autowired
	ObjectMapper mapper;

	@Autowired
	MenuMtbDao menuMtbDao;

	@Autowired
	SubMenuMtbDao subMenuMtbDao;

	@Autowired
	DetailMenuMtbDao detailMenuMtbDao;

	@Autowired
	DetailMenuMtbService detailMenuMtbService;

	@Autowired
	ComponentMtbService componentMtbService;

	@Autowired
	SubComponentMtbService subComponentMtbService;

	@Value("${farm.secret.key}")
	private String secretKey;

	@Override
	public List<SubMenuVO> findAll() {

		List<SubMenuVO> voList = new ArrayList<>();
		List<SubMenuMtb> mtbList = subMenuMtbDao.findAll();

		for (SubMenuMtb mtb : mtbList) {
			SubMenuVO vo = new SubMenuVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}
		return voList;
	}

	@Override
	public SubMenuVO findByUId(String uid) {

		SubMenuVO vo = new SubMenuVO();
		SubMenuMtb mtb = subMenuMtbDao.findByUId(uid);
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(uid, vo);
		}
		return vo;
	}
	
	@Override
	public SubMenuVO findBySubMenuId(String subMenuId) {

		String methodName = "[" + Thread.currentThread().getStackTrace()[1].getMethodName() + "]";
		log.info(className + methodName + BEGIN);

		SubMenuVO vo = new SubMenuVO();
		SubMenuMtb mtb = subMenuMtbDao.findBySubMenuId(subMenuId.toUpperCase());
		if (null != mtb) {
			BeanUtils.copyProperties(mtb, vo);
			getMappingList(mtb.getSubMenuUid(), vo);
		}
		log.info(className + methodName + END);
		return vo;
	}

	@Override
	public SubMenuVO save(SubMenuVO vo) {

		SubMenuMtb mtb = new SubMenuMtb();
		BeanUtils.copyProperties(vo, mtb);

		MenuMtb menuMtb = menuMtbDao.findByUId(vo.getMenuUid());

		if (null != menuMtb) {
			mtb.setMenuMtb(menuMtb);
			mtb.setSubMenuUid(null);
			mtb.setSubMenuId(formatId(menuMtb.getMenuId() + UNDER_SQUARE + vo.getSubMenuName()));
			mtb.setStatus(true);
			mtb.setActionType(vo.getActionType().toUpperCase());
			mtb.setLastAction(INSERT); // I-Insert
			mtb.setCreatedBy(!isEmptyOrNull(vo.getCreatedBy()) ? vo.getCreatedBy() : SYSTEM);
			mtb.setCreatedDate(new Timestamp(new Date().getTime()));

			mtb = subMenuMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);
		}
		return vo;
	}

	@Override
	public SubMenuVO updateByUid(String subMenuUid, SubMenuVO vo) {

		SubMenuMtb mtb = subMenuMtbDao.findByUId(subMenuUid);
		MenuMtb menuMtb = menuMtbDao.findByUId(vo.getMenuUid());

		if (null != menuMtb && null != mtb) {
			mtb.setMenuMtb(menuMtb);
			mtb.setSubMenuId(!isEmptyOrNull(vo.getSubMenuId()) ? vo.getSubMenuId() : mtb.getSubMenuId());
			mtb.setSubMenuName(!isEmptyOrNull(vo.getSubMenuName()) ? vo.getSubMenuName() : mtb.getSubMenuName());
			mtb.setLogoPath(!isEmptyOrNull(vo.getLogoPath()) ? vo.getLogoPath() : mtb.getLogoPath());
			mtb.setActionType(!isEmptyOrNull(vo.getActionType()) ? vo.getActionType() : mtb.getActionType());
			mtb.setAction(!isEmptyOrNull(vo.getAction()) ? vo.getAction() : mtb.getAction());
			mtb.setPriority(null != vo.getPriority() ? vo.getPriority() : mtb.getPriority());
			mtb.setStatus(vo.getStatus() != null ? vo.getStatus() : mtb.getStatus());
			mtb.setLastAction(!isEmptyOrNull(vo.getLastAction()) ? vo.getLastAction().toUpperCase() : UPDATE); // U-Update
			mtb.setRemarks(!isEmptyOrNull(vo.getRemarks()) ? vo.getRemarks() : mtb.getRemarks());
			mtb.setModifiedBy(!isEmptyOrNull(vo.getModifiedBy()) ? vo.getModifiedBy() : SYSTEM);
			mtb.setModifiedDate(new Timestamp(new Date().getTime()));

			mtb = subMenuMtbDao.save(mtb);
			BeanUtils.copyProperties(mtb, vo);

		} else {
			log.info(className + "SubMenu not exist");
		}
		return vo;
	}

	@Override
	public void deleteByUid(String subMenuUid) {
		subMenuMtbDao.deleteByUid(subMenuUid);
	}

	@Override
	public List<SubMenuVO> findAllByMenuUid(String menuUid) {

		List<SubMenuVO> voList = new ArrayList<>();
		List<SubMenuMtb> packageMtbs = subMenuMtbDao.findAllByMenuUid(menuUid);

		System.out.println("List:" + packageMtbs);
		for (SubMenuMtb mtb : packageMtbs) {
			SubMenuVO vo = new SubMenuVO();
			BeanUtils.copyProperties(mtb, vo);
			voList.add(vo);
		}

		return voList;
	}

	@Override
	@Cacheable(value = "SubMenuVO", key = "#root.args[0] + ':' + #root.args[1]")
	public List<SubMenuVO> findAllByMenuUidFromCache(String packageId, String menuUid, String menuUidEnc,
			String animalUid) {

		List<SubMenuVO> list = findAllByMenuUid(menuUid);
		log.info("LIST SIZE=> " + list.size());
		if (null != list && !list.isEmpty()) {
			for (SubMenuVO subMenuVO : list) {
				List<DetailMenuVO> detailMenuVOs = detailMenuMtbService.findAllBySubMenuUid(subMenuVO.getSubMenuUid());

				for (DetailMenuVO detailMenuVO : detailMenuVOs) {
					List<ComponentVO> componentVOs = componentMtbService
							.findAllByDetailMenuUid(detailMenuVO.getDetailMenuUid());

					for (ComponentVO componentVO : componentVOs) {

						List<SubComponentVO> subComponentVOs = subComponentMtbService
								.findAllByComponentUidAndPackageId(componentVO.getCompUid(), packageId);

						componentVO.getSubComponentVOs().addAll(subComponentVOs);

					}
					detailMenuVO.getComponentVOs().addAll(componentVOs);

					if (!isEmptyOrNull(detailMenuVO.getAction())) {
						String param0 = CommonUtil.getEncryptedData(subMenuVO.getSubMenuId(), secretKey);
						detailMenuVO.setAction(MessageFormat.format(detailMenuVO.getAction(), param0));
					}
				}
				String param1 = CommonUtil.getEncryptedData(subMenuVO.getSubMenuId(), secretKey);
				subMenuVO.setAction(MessageFormat.format(subMenuVO.getAction() != null ? subMenuVO.getAction() : EMPTY,
						menuUidEnc, param1, animalUid));
				subMenuVO.getDetailMenuVOs().addAll(detailMenuVOs);
			}
		}
		return list;

	}

	/**
	 * To get PackageMtb List mapped By SubMenuMtb
	 */
	private void getMappingList(String uid, SubMenuVO subMenuVO) {

		subMenuVO.setDetailMenuVOs(new ArrayList<>());
		List<DetailMenuMtb> subMenuMtbs = detailMenuMtbDao.findAllBySubMenuUid(uid);

		for (DetailMenuMtb mtb : subMenuMtbs) {
			DetailMenuVO detailMenuVO = new DetailMenuVO();
			BeanUtils.copyProperties(mtb, detailMenuVO);
			subMenuVO.getDetailMenuVOs().add(detailMenuVO);
		}
	}
}
