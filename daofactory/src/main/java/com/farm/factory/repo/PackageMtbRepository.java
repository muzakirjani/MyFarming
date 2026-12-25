package com.farm.factory.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.PackageMtb;

@Repository
public interface PackageMtbRepository extends JpaRepository<PackageMtb, String>, JpaSpecificationExecutor<PackageMtb> {

	public Optional<PackageMtb> findByPackageId(String packageId);

	public List<PackageMtb> findPackageMtbsByMerchantMtbsMerchantUidOrderByPriority(String merchantUid);

}
