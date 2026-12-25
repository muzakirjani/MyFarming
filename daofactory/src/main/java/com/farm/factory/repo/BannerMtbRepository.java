package com.farm.factory.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.BannerMtb;

@Repository
public interface BannerMtbRepository extends JpaRepository<BannerMtb, String>, JpaSpecificationExecutor<BannerMtb> {

	public Optional<BannerMtb> findByBannerId(String bannerId);
	
	public List<BannerMtb> findAllByBannerTypeAndStatusOrderByPriorityAsc(String bannerType, Boolean status);

}
