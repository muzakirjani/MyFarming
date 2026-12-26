package com.farm.factory.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.MerchantMtb;

@Repository
public interface MerchantMtbRepository extends JpaRepository<MerchantMtb, String>, JpaSpecificationExecutor<MerchantMtb> {

	public Optional<MerchantMtb> findByMerchantId(String merchantId);

	public List<MerchantMtb> findMerchantMtbsByPackageMtbsPackageUid(String packageUid);

	public boolean existsByMerchantUidAndPackageMtbsPackageUidAndStatusTrue(String merchantUid, String packageUid);
}
