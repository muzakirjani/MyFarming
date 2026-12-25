package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.FooterLinkMtb;
import com.farm.factory.manage.dao.FooterLinkMtbDao;
import com.farm.factory.repo.FooterLinkMtbRepository;

public class FooterLinkMtbDaoImpl implements FooterLinkMtbDao {

	@Autowired
	FooterLinkMtbRepository repository;

	@Override
	@Cacheable("FooterLinkMtbs")
	public List<FooterLinkMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public FooterLinkMtb findByUId(String uid) {
		Optional<FooterLinkMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public FooterLinkMtb findByMenuId(String subMenuId) {
		Optional<FooterLinkMtb> optional = repository.findByMenuId(subMenuId);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public FooterLinkMtb save(FooterLinkMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String componentUid) {
		repository.deleteById(componentUid);
	}

}
