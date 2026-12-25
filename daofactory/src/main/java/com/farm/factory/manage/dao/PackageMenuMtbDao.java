package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.PackageMenuMtb;

public interface PackageMenuMtbDao {

	public List<PackageMenuMtb> findAll();

	public PackageMenuMtb findById(String packageUid, String menuUid);

	public PackageMenuMtb save(PackageMenuMtb mtb);

	public void deleteByPackageUid(String packageUid);

}
