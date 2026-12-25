package com.farm.factory.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.farm.factory.entity.MenuMtb;

@Repository
public interface MenuMtbRepository extends JpaRepository<MenuMtb, String>, JpaSpecificationExecutor<MenuMtb> {

	public List<MenuMtb> findMenuMtbsByPackageMtbsPackageUidOrderByPriority(String packageUid);

	@Query(value = "SELECT m.menu_uid,m.menu_category,m.menu_id,m.menu_name,m.action_type,m.action," + "m.logo_path,m.status,m.last_action,m.remarks,"
			+ "m.created_by,m.created_date,m.modified_by,m.modified_date, pm.priority " + "FROM package_menu_mtb pm JOIN menu_mtb m "
			+ "ON pm.menu_uid = m.menu_uid WHERE pm.package_uid = ?1 " + "order by pm.priority", nativeQuery = true)
	public List<MenuMtb> findMenuMtbsByPackageMtbsPackageUid(String packageUid);
}
