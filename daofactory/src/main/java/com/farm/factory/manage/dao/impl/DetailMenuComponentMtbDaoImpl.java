package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.farm.factory.entity.DetailMenuComponentId;
import com.farm.factory.entity.DetailMenuComponentMtb;
import com.farm.factory.manage.dao.DetailMenuComponentMtbDao;
import com.farm.factory.repo.DetailMenuComponentMtbRepository;

public class DetailMenuComponentMtbDaoImpl implements DetailMenuComponentMtbDao {

	@Autowired
	DetailMenuComponentMtbRepository repository;

	@Override
	public List<DetailMenuComponentMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public DetailMenuComponentMtb findById(String detailMenuUid, String compUid) {

		DetailMenuComponentId id = DetailMenuComponentId.builder().detailMenuUid(detailMenuUid).compUid(compUid).build();
		Optional<DetailMenuComponentMtb> optional = repository.findById(id);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public DetailMenuComponentMtb save(DetailMenuComponentMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByDetailMenuUid(String detailMenuUid) {
		repository.deleteByDetailMenuUid(detailMenuUid);
	}

}
