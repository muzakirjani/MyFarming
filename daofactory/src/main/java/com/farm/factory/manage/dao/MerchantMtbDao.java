package com.farm.factory.manage.dao;

import java.util.List;

import com.farm.factory.entity.MerchantMtb;

public interface MerchantMtbDao {

	public List<MerchantMtb> findAll();

	public MerchantMtb findByUId(String uid);

	public boolean hasActivePackage(String merchantUid, String packageUid);

	public MerchantMtb findByMerchantId(String mid);

	public MerchantMtb save(MerchantMtb mtb);

	public void deleteByUid(String merchantUid);

	public List<MerchantMtb> findAllByPackageUid(String packageUid);

}
