package com.farm.factory.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.SubMenuMtb;

@Repository
public interface SubMenuMtbRepository extends JpaRepository<SubMenuMtb, String>, JpaSpecificationExecutor<SubMenuMtb> {

	public Optional<SubMenuMtb> findBySubMenuId(String subMenuId);

	public List<SubMenuMtb> findSubMenuMtbsByMenuMtbMenuUidOrderByPriority(String menuUid);

}
