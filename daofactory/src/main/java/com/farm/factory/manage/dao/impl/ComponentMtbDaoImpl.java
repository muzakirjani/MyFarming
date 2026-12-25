package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.ComponentMtb;
import com.farm.factory.manage.dao.ComponentMtbDao;
import com.farm.factory.repo.ComponentMtbRepository;

public class ComponentMtbDaoImpl implements ComponentMtbDao {

	@Autowired
	ComponentMtbRepository repository;

	@Override
	public List<ComponentMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public ComponentMtb findByUId(String uid) {
		Optional<ComponentMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public ComponentMtb save(ComponentMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String componentUid) {
		repository.deleteById(componentUid);
	}

	@Override
	@Cacheable(value="ComponentMtb", key="#detailMenuUid")
	public List<Object[]> findAllByDetailMenuUid(String detailMenuUid) {

		return repository.findComponentMtbsByDetailMenuMtbsDetailMenuUid(detailMenuUid);
	}

}
