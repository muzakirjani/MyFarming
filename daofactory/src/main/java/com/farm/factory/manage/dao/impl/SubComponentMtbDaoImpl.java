package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.SubComponentMtb;
import com.farm.factory.manage.dao.SubComponentMtbDao;
import com.farm.factory.repo.SubComponentMtbRepository;

public class SubComponentMtbDaoImpl implements SubComponentMtbDao {

	@Autowired
	SubComponentMtbRepository repository;

	@Override
	public List<SubComponentMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public SubComponentMtb findByUId(String uid) {
		Optional<SubComponentMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public SubComponentMtb save(SubComponentMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String subComponentUid) {
		repository.deleteById(subComponentUid);
	}

	@Override
	@Cacheable(value="SubComponentMtb", key="#compUid")
	public List<SubComponentMtb> findAllByCompUid(String compUid) {
		return repository.findSubComponentMtbsByComponentMtbCompUidOrderByPriorityAsc(compUid);
	}

	@Override
	@Cacheable(value="SubComponentMtb", key="#compId")
	public List<SubComponentMtb> findAllByCompId(String compId) {
		return repository.findSubComponentMtbsByComponentMtbCompIdOrderByPriorityAsc(compId);
	}
}
