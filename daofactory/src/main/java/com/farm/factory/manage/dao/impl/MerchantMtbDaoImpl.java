package com.farm.factory.manage.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;

import com.farm.factory.entity.MerchantMtb;
import com.farm.factory.manage.dao.MerchantMtbDao;
import com.farm.factory.repo.MerchantMtbRepository;

public class MerchantMtbDaoImpl implements MerchantMtbDao {

	@Autowired
	MerchantMtbRepository repository;

	@Override
	public List<MerchantMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public MerchantMtb findByUId(String uid) {
		Optional<MerchantMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public boolean hasActivePackage(String merchantUid, String packageUid) {
		return repository.existsByMerchantUidAndPackageMtbsPackageUidAndStatusTrue(merchantUid, packageUid);
	}

	@Override
	public MerchantMtb findByMerchantId(String mid) {
		Optional<MerchantMtb> optional = repository.findByMerchantId(mid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public MerchantMtb save(MerchantMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String merchantUid) {
		repository.deleteById(merchantUid);
	}

	@Override
	public List<MerchantMtb> findAllByPackageUid(String packageUid) {
		return repository.findMerchantMtbsByPackageMtbsPackageUid(packageUid);
	}
}
