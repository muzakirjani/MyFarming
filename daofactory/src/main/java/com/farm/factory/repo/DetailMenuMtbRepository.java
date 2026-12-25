package com.farm.factory.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.DetailMenuMtb;

@Repository
public interface DetailMenuMtbRepository extends JpaRepository<DetailMenuMtb, String>, JpaSpecificationExecutor<DetailMenuMtb> {

	public List<DetailMenuMtb> findDetailMenuMtbsBySubMenuMtbSubMenuUidOrderByPriority(String subMenuUid);

}
