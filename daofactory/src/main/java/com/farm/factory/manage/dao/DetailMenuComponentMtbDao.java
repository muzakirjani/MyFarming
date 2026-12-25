package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.DetailMenuComponentMtb;

public interface DetailMenuComponentMtbDao {

	public List<DetailMenuComponentMtb> findAll();

	public DetailMenuComponentMtb findById(String detailMenuUid, String compUid);

	public void deleteByDetailMenuUid(String detailMenuUid);

	public DetailMenuComponentMtb save(DetailMenuComponentMtb mtb);

}
