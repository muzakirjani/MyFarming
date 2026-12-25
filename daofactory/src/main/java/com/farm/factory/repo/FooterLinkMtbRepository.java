package com.farm.factory.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.FooterLinkMtb;

@Repository
public interface FooterLinkMtbRepository extends JpaRepository<FooterLinkMtb, String>, JpaSpecificationExecutor<FooterLinkMtb> {

	public Optional<FooterLinkMtb> findByMenuId(String subMenuId);
	
}
