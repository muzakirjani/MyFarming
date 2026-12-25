package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.BannerMtb;

public interface BannerMtbDao {

	public List<BannerMtb> findAll();

	public BannerMtb findByUId(String uid);
	
	public BannerMtb findByBannerId(String bannerId);

	public BannerMtb save(BannerMtb mtb);

	public void deleteByUid(String componentUid);

	public List<BannerMtb> findAllByBannerType(String bannerType, boolean status);

}
