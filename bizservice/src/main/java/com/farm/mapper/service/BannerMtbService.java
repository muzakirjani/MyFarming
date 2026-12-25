package com.farm.mapper.service;

import java.util.List;

import com.farm.mapper.vo.BannerVO;

public interface BannerMtbService {

	public List<BannerVO> findAll();

	public BannerVO findByUId(String uid);
	
	public BannerVO findByBannerId(String bannerId);

	public BannerVO save(BannerVO mtb);

	public BannerVO updateByUid(String bannerUid, BannerVO vo);

	public void deleteByUid(String bannerUid);
	
	public List<BannerVO> findAllByBannerType(String bannerType);

}
