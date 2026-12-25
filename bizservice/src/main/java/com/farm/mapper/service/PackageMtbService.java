package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.PackageVO;

public interface PackageMtbService extends CommonContants {

	public List<PackageVO> findAll();

	public PackageVO findByUId(String uid);

	public PackageVO findByPackageId(String packageId);

	public PackageVO save(PackageVO vo);

	public PackageVO updateByUid(String packageUid, PackageVO vo);

	public void deleteByUid(String packageUid);

	public List<PackageVO> findAllByMerchantUid(String merchantUid);

	public PackageVO updatePackageAndMenuMapping(String packageUid, List<String> menus);
	
	public void addServicesToCache(String packageUid);
	
	public PackageVO getServicesFromCacheByUId(String packageUid);

}
