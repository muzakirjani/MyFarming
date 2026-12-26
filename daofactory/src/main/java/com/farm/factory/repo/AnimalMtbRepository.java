package com.farm.factory.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.AnimalMtb;

@Repository
public interface AnimalMtbRepository extends JpaRepository<AnimalMtb, String>, JpaSpecificationExecutor<AnimalMtb> {

	public Optional<AnimalMtb> findByMerchantMtbMerchantUidAndPackageMtbPackageUidAndAnimalId(String merchantUid, String packageUid, String animalId);

	public Optional<AnimalMtb> findByMerchantMtbMerchantUidAndPackageMtbPackageUidAndAnimalUid(String merchantUid, String packageUid,
			String animalUid);

	public Optional<AnimalMtb> findByMerchantMtbMerchantUidAndPackageMtbPackageUidAndAnimalUidAndStatusTrue(String merchantUid,
			String packageUid, String animalUid);

	public List<AnimalMtb> findAnimalMtbsByMerchantMtbMerchantUidAndPackageMtbPackageUidOrderByModifiedDateDesc(String merchantUid,
			String packageUid);

}
