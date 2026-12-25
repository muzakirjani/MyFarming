package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.DetailMenuComponentVO;

public interface DetailMenuComponentMtbService extends CommonContants {

	public List<DetailMenuComponentVO> findAll();

	public DetailMenuComponentVO findByUId(String detailMenuUid, String compUid);

	public DetailMenuComponentVO save(DetailMenuComponentVO mtb);

	public void deleteByDetailMenuUid(String detailMenuUid);

	public void updateDetailMenuAndComponentMapping(String detailMenuUid, List<DetailMenuComponentVO> vos);

}
