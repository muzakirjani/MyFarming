package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.ComponentMtb;

public interface ComponentMtbDao {

	public List<ComponentMtb> findAll();

	public ComponentMtb findByUId(String uid);

	public ComponentMtb save(ComponentMtb mtb);

	public void deleteByUid(String componentUid);

	public List<Object[]> findAllByDetailMenuUid(String detailMenuUid);

}
