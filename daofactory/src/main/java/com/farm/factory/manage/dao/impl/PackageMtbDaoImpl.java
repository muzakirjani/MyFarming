package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.PackageMtb;
import com.farm.factory.manage.dao.PackageMtbDao;
import com.farm.factory.repo.PackageMtbRepository;

public class PackageMtbDaoImpl implements PackageMtbDao {

	@Autowired
	PackageMtbRepository repository;

	@Override
	public List<PackageMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public PackageMtb findByUId(String uid) {
		Optional<PackageMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public PackageMtb findByPackageId(String mid) {
		Optional<PackageMtb> optional = repository.findByPackageId(mid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public PackageMtb save(PackageMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String packageUid) {
		repository.deleteById(packageUid);
	}

	@Override
	public List<PackageMtb> findAllByMerchantUid(String merchantUid) {
		return repository.findPackageMtbsByMerchantMtbsMerchantUidOrderByPriority(merchantUid);
	}

}
