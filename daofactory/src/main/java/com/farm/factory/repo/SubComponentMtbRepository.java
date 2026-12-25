package com.farm.factory.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.SubComponentMtb;

@Repository
public interface SubComponentMtbRepository extends JpaRepository<SubComponentMtb, String>, JpaSpecificationExecutor<SubComponentMtb> {

	public List<SubComponentMtb> findSubComponentMtbsByComponentMtbCompUidOrderByPriorityAsc(String compUid);

	public List<SubComponentMtb> findSubComponentMtbsByComponentMtbCompIdOrderByPriorityAsc(String compId);

}
