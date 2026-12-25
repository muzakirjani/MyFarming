package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.FooterLinkMtb;

public interface FooterLinkMtbDao {

	public List<FooterLinkMtb> findAll();

	public FooterLinkMtb findByUId(String uid);
	
	public FooterLinkMtb findByMenuId(String subMenuId);

	public FooterLinkMtb save(FooterLinkMtb mtb);

	public void deleteByUid(String componentUid);

}
