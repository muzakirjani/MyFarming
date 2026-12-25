package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.SubComponentVO;

public interface SubComponentMtbService extends CommonContants {

	public List<SubComponentVO> findAll();

	public SubComponentVO findByUId(String uid);

	public SubComponentVO save(SubComponentVO vo);

	public SubComponentVO updateByUid(String subComponentUid, SubComponentVO vo);

	public void deleteByUid(String subComponentUid);

	public List<SubComponentVO> findAllByComponentUid(String componentUid);
	
	public List<SubComponentVO> findAllByComponentUidAndPackageId(String componentUid, String packageId);

	public List<SubComponentVO> findAllByComponentId(String componentId);
	
}
