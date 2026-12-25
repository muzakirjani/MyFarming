package com.farm.factory.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.farm.factory.entity.DetailMenuComponentId;
import com.farm.factory.entity.DetailMenuComponentMtb;

@Repository
public interface DetailMenuComponentMtbRepository
		extends JpaRepository<DetailMenuComponentMtb, DetailMenuComponentId>, JpaSpecificationExecutor<DetailMenuComponentMtb> {

	@Transactional
	@Modifying
	@Query(value = "DELETE FROM detail_menu_component_mtb WHERE detail_menu_uid = ?1", nativeQuery = true)
	public void deleteByDetailMenuUid(String detailMenuUid);

}
