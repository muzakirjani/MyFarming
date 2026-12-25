package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.SubMenuVO;

public interface SubMenuMtbService extends CommonContants {

	public List<SubMenuVO> findAll();

	public SubMenuVO findByUId(String uid);

	public SubMenuVO findBySubMenuId(String subMenuId);
	
	public SubMenuVO save(SubMenuVO mtb);

	public SubMenuVO updateByUid(String subMenuUid, SubMenuVO vo);

	public void deleteByUid(String subMenuUid);

	public List<SubMenuVO> findAllByMenuUid(String menuUid);
	
	public List<SubMenuVO> findAllByMenuUidFromCache(String menuUid, String packageId, String menuUidEnc, String animalUid);

}
