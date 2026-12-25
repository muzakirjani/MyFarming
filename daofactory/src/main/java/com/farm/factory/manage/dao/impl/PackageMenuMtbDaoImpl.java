package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.farm.factory.entity.PackageMenuId;
import com.farm.factory.entity.PackageMenuMtb;
import com.farm.factory.manage.dao.PackageMenuMtbDao;
import com.farm.factory.repo.PackageMenuMtbRepository;

public class PackageMenuMtbDaoImpl implements PackageMenuMtbDao {

	@Autowired
	PackageMenuMtbRepository repository;

	@Override
	public List<PackageMenuMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public PackageMenuMtb findById(String packageUid, String menuUid) {

		PackageMenuId id = PackageMenuId.builder().packageUid(packageUid).menuUid(menuUid).build();
		Optional<PackageMenuMtb> optional = repository.findById(id);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public PackageMenuMtb save(PackageMenuMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByPackageUid(String detailMenuUid) {
		repository.deleteByPackageUid(detailMenuUid);
	}

}
