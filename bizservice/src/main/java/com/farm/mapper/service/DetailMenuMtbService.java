package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.DetailMenuVO;

public interface DetailMenuMtbService extends CommonContants {

	public List<DetailMenuVO> findAll();

	public DetailMenuVO findByUId(String uid);

	public DetailMenuVO save(DetailMenuVO mtb);

	public DetailMenuVO updateByUid(String detailMenuUid, DetailMenuVO vo);

	public void deleteByUid(String menuUid);

	public List<DetailMenuVO> findAllBySubMenuUid(String subMenuUid);

	public DetailMenuVO updateDetailMenuAndComponentMapping(String detailMenuUid, List<String> components);

}
