package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.DetailMenuMtb;
import com.farm.factory.manage.dao.DetailMenuMtbDao;
import com.farm.factory.repo.DetailMenuMtbRepository;

public class DetailMenuMtbDaoImpl implements DetailMenuMtbDao {

	@Autowired
	DetailMenuMtbRepository repository;

	@Override
	public List<DetailMenuMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public DetailMenuMtb findByUId(String uid) {
		Optional<DetailMenuMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public DetailMenuMtb save(DetailMenuMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String detailMenuUid) {
		repository.deleteById(detailMenuUid);
	}

	@Override
	@Cacheable(value="DetailMenuMtb", key="#subMenuUid")
	public List<DetailMenuMtb> findAllBySubMenuUid(String subMenuUid) {
		return repository.findDetailMenuMtbsBySubMenuMtbSubMenuUidOrderByPriority(subMenuUid);
	}

}
