package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.ComponentVO;

public interface ComponentMtbService extends CommonContants {

	public List<ComponentVO> findAll();

	public ComponentVO findByUId(String uid);

	public ComponentVO save(ComponentVO vo);

	public ComponentVO updateByUid(String componentUid, ComponentVO vo);

	public void deleteByUid(String componentUid);

	public List<ComponentVO> findAllByDetailMenuUid(String detailMenuUid);

}
