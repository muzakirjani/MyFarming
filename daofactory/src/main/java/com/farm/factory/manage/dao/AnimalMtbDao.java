package com.farm.factory.manage.dao;

import java.util.LinkedHashMap;
import java.util.List;

import com.farm.factory.entity.AnimalMtb;

public interface AnimalMtbDao {

	public List<AnimalMtb> findAll();

	public AnimalMtb findByUid(String uid);

	public AnimalMtb findByAnimalId(String merchantUid, String packageUid, String animalId);

	public AnimalMtb save(AnimalMtb vo);

	public void deleteByUid(String animalUid);

	public List<AnimalMtb> findAllByMerchantUidAndPackageUid(String merchantUid, String packageUid);

	public List<AnimalMtb> getSearchList(LinkedHashMap<String, String> compMap, String ignoreFields);

	public AnimalMtb findByAnimalUid(String merchantUid, String packageUid, String animalUid);
}
