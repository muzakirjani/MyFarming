package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.SubMenuMtb;

public interface SubMenuMtbDao {

	public List<SubMenuMtb> findAll();

	public SubMenuMtb findByUId(String uid);
	
	public SubMenuMtb findBySubMenuId(String subMenuId);

	public SubMenuMtb save(SubMenuMtb mtb);

	public void deleteByUid(String subMenuUid);

	public List<SubMenuMtb> findAllByMenuUid(String menuUid);
	
}
