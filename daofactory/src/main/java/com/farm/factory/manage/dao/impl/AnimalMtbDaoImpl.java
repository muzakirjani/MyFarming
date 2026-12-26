package com.farm.factory.manage.dao.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;

import com.farm.factory.entity.AnimalMtb;
import com.farm.factory.manage.dao.AnimalMtbDao;
import com.farm.factory.repo.AnimalMtbRepository;
import com.farm.factory.repo.AnimalMtbSpecification;

import jakarta.persistence.EntityManager;

public class AnimalMtbDaoImpl implements AnimalMtbDao {

	@Autowired
	AnimalMtbRepository repository;

	@Autowired
	private EntityManager entityManager;

	@Override
	public List<AnimalMtb> findAll() {
		return repository.findAll();
	}

	@Override
	public AnimalMtb findByUid(String uid) {
		Optional<AnimalMtb> optional = repository.findById(uid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public AnimalMtb findByAnimalId(String merchantUid, String packageUid, String animalId) {
		Optional<AnimalMtb> optional = repository.findByMerchantMtbMerchantUidAndPackageMtbPackageUidAndAnimalId(merchantUid, packageUid, animalId);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public AnimalMtb findByAnimalUid(String merchantUid, String packageUid, String animalUid) {
		Optional<AnimalMtb> optional = repository
				.findByMerchantMtbMerchantUidAndPackageMtbPackageUidAndAnimalUidAndStatusTrue(merchantUid, packageUid,
						animalUid);
		return optional.isPresent() ? optional.get() : null;
	}

	@Override
	public AnimalMtb save(AnimalMtb mtb) {
		return repository.save(mtb);
	}

	@Override
	public void deleteByUid(String animalUid) {
		repository.deleteById(animalUid);
	}

	@Override
	public List<AnimalMtb> findAllByMerchantUidAndPackageUid(String merchantUid, String packageUid) {
		return repository.findAnimalMtbsByMerchantMtbMerchantUidAndPackageMtbPackageUidOrderByModifiedDateDesc(merchantUid, packageUid);
	}

	@Override
	public List<AnimalMtb> getSearchList(LinkedHashMap<String, String> compMap, String ignoreFields) {
		Specification<AnimalMtb> spec = AnimalMtbSpecification.searchByCriteria(compMap, ignoreFields);
		return repository.findAll(spec);
	}
}
