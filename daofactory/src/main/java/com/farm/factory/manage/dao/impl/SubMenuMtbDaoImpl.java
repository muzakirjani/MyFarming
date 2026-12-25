package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.MerchantMtb;
import com.farm.factory.entity.SubMenuMtb;
import com.farm.factory.manage.dao.SubMenuMtbDao;
import com.farm.factory.repo.SubMenuMtbRepository;

public class SubMenuMtbDaoImpl implements SubMenuMtbDao {

	@Autowired
	SubMenuMtbRepository repository;

	@Override
	public List<SubMenuMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public SubMenuMtb findByUId(String uid) {
		Optional<SubMenuMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}
	
	@Override
	public SubMenuMtb findBySubMenuId(String subMenuId) {
		Optional<SubMenuMtb> optional = repository.findBySubMenuId(subMenuId);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public SubMenuMtb save(SubMenuMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String subMenuUid) {
		repository.deleteById(subMenuUid);
	}

	@Override
	@Cacheable(value="SubMenuMtb", key="#menuUid")
	public List<SubMenuMtb> findAllByMenuUid(String menuUid) {
		return repository.findSubMenuMtbsByMenuMtbMenuUidOrderByPriority(menuUid);
	}

}
