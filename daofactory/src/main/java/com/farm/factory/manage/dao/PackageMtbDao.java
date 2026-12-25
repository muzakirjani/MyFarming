package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.PackageMtb;

public interface PackageMtbDao {

	public List<PackageMtb> findAll();

	public PackageMtb findByUId(String uid);

	public PackageMtb findByPackageId(String mid);

	public PackageMtb save(PackageMtb mtb);

	public void deleteByUid(String packageUid);

	public List<PackageMtb> findAllByMerchantUid(String merchantUid);

}
