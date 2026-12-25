package com.farm.mapper.service;

import java.util.LinkedHashMap;
import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.PackageMenuVO;

public interface PackageMenuMtbService extends CommonContants {

	public List<PackageMenuVO> findAll();

	public PackageMenuVO findByUId(String packageUid, String menuUid);

	public PackageMenuVO save(PackageMenuVO mtb);

	public void deleteByPackageUid(String packageUid);

	public void updatePackageAndMenuMapping(String packageUid, LinkedHashMap<String, Integer> menus);

}
