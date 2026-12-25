package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.farm.factory.entity.MenuMtb;
import com.farm.factory.manage.dao.MenuMtbDao;
import com.farm.factory.repo.MenuMtbRepository;

public class MenuMtbDaoImpl implements MenuMtbDao {

	@Autowired
	MenuMtbRepository repository;

	@Override
	public List<MenuMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public MenuMtb findByUId(String uid) {
		Optional<MenuMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public MenuMtb save(MenuMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String menuUid) {
		repository.deleteById(menuUid);
	}

	@Override
	public List<MenuMtb> findAllByPackageUid(String packageUid) {
		return repository.findMenuMtbsByPackageMtbsPackageUid(packageUid);
	}
}
