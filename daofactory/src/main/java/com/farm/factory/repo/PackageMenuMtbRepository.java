package com.farm.factory.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.farm.factory.entity.PackageMenuId;
import com.farm.factory.entity.PackageMenuMtb;

@Repository
public interface PackageMenuMtbRepository extends JpaRepository<PackageMenuMtb, PackageMenuId>, JpaSpecificationExecutor<PackageMenuMtb> {

	@Transactional
	@Modifying
	@Query(value = "DELETE FROM package_menu_mtb WHERE package_uid = ?1", nativeQuery = true)
	public void deleteByPackageUid(String packageUid);

}
