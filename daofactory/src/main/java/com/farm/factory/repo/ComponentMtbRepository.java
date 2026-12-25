package com.farm.factory.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.ComponentMtb;

@Repository
public interface ComponentMtbRepository extends JpaRepository<ComponentMtb, String>, JpaSpecificationExecutor<ComponentMtb> {

	public List<ComponentMtb> findComponentMtbsByDetailMenuMtbsDetailMenuUidOrderByPriority(String detailMenuUid);

	// Refer ComponentMtbServiceImpl.findAllByDetailMenuUid method
	@Query(value = "SELECT c.comp_uid,c.comp_id, c.comp_name, c.tool_tip,c.comp_type,c.action_type,c.action,"
			+ "c.logo_path,c.status,c.last_action,c.remarks,c.regex,c.value," + "c.hint, c.place_holder, c.minlength, c.maxlength,"
			+ "c.created_by,c.created_date,c.modified_by,c.modified_date," + " dc.priority, dc.required, dc.disabled "
			+ " FROM detail_menu_component_mtb dc JOIN component_mtb c " + " ON dc.comp_uid = c.comp_uid WHERE dc.detail_menu_uid = ?1 "
			+ "order by dc.priority", nativeQuery = true)
	public List<Object[]> findComponentMtbsByDetailMenuMtbsDetailMenuUid(String detailMenuUid);

}
