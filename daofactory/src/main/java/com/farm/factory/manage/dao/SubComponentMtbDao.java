package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.SubComponentMtb;

public interface SubComponentMtbDao {

	public List<SubComponentMtb> findAll();

	public SubComponentMtb findByUId(String uid);

	public SubComponentMtb save(SubComponentMtb vo);

	public void deleteByUid(String subComponentUid);

	public List<SubComponentMtb> findAllByCompUid(String componentUid);

	public List<SubComponentMtb> findAllByCompId(String componentId);
}
