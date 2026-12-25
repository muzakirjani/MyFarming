package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.MenuVO;

public interface MenuMtbService extends CommonContants {

	public List<MenuVO> findAll();

	public MenuVO findByUId(String uid);

	public MenuVO save(MenuVO mtb);

	public MenuVO updateByUid(String menuUid, MenuVO vo);

	public void deleteByUid(String menuUid);
}
