package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.BannerMtb;
import com.farm.factory.manage.dao.BannerMtbDao;
import com.farm.factory.repo.BannerMtbRepository;

public class BannerMtbDaoImpl implements BannerMtbDao {

	@Autowired
	BannerMtbRepository repository;

	@Override
	public List<BannerMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public BannerMtb findByUId(String uid) {
		Optional<BannerMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}
	
	@Override
	public BannerMtb findByBannerId(String bannerId) {
		Optional<BannerMtb> optional = repository.findByBannerId(bannerId);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public BannerMtb save(BannerMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String componentUid) {
		repository.deleteById(componentUid);
	}

	@Override
	@Cacheable(value="BannerMtb", key="#bannerType")
	public List<BannerMtb> findAllByBannerType(String bannerType, boolean status) {
		return repository.findAllByBannerTypeAndStatusOrderByPriorityAsc(bannerType, status);
	}

}
