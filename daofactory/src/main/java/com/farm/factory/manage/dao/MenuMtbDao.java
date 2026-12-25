package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.MenuMtb;

public interface MenuMtbDao {

	public List<MenuMtb> findAll();

	public MenuMtb findByUId(String uid);

	public MenuMtb save(MenuMtb mtb);

	public void deleteByUid(String menuUid);

	public List<MenuMtb> findAllByPackageUid(String uid);
}
