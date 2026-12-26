package com.farm.mapper.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.AnimalVO;

public interface AnimalMtbService extends CommonContants {

	public List<AnimalVO> findAll();

	public AnimalVO findByUid(String uid);

	public AnimalVO findByAnimalId(String merchantUid, String packageUid, String animalId);

	public AnimalVO save(AnimalVO vo);

	public AnimalVO updateByUid(String animalUid, AnimalVO vo);

	public AnimalVO updateByAnimalUid(String merchantUid, String packageUid, String animalUid, AnimalVO vo);

	public void deleteByUid(String animalUid);

	public boolean softDeleteByAnimalUid(String merchantUid, String packageUid, String animalUid);

	public List<AnimalVO> findAllByMerchantUidAndPackageUid(String merchantUid, String packageUid);

	public List<Map<String, String>> getSearchList(LinkedHashMap<String, String> compMap, String ignoreFields, String menuUidEnc, String subMenuId);

	public AnimalVO findByAnimalUid(String merchantUid, String packageUid, String animalUid);
}
