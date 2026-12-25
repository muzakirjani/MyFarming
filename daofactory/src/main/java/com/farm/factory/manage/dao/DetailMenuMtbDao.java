package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.DetailMenuMtb;

public interface DetailMenuMtbDao {

	public List<DetailMenuMtb> findAll();

	public DetailMenuMtb findByUId(String uid);

	public DetailMenuMtb save(DetailMenuMtb mtb);

	public void deleteByUid(String detailMenuUid);

	public List<DetailMenuMtb> findAllBySubMenuUid(String subMenuUid);
}
