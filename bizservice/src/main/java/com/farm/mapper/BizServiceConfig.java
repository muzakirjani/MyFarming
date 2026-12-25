package com.farm.mapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.farm.factory.manage.dao.AnimalMtbDao;
import com.farm.factory.manage.dao.BannerMtbDao;
import com.farm.factory.manage.dao.ComponentMtbDao;
import com.farm.factory.manage.dao.DetailMenuComponentMtbDao;
import com.farm.factory.manage.dao.DetailMenuMtbDao;
import com.farm.factory.manage.dao.FooterLinkMtbDao;
import com.farm.factory.manage.dao.MenuMtbDao;
import com.farm.factory.manage.dao.MerchantMtbDao;
import com.farm.factory.manage.dao.PackageMenuMtbDao;
import com.farm.factory.manage.dao.PackageMtbDao;
import com.farm.factory.manage.dao.SubComponentMtbDao;
import com.farm.factory.manage.dao.SubMenuMtbDao;
import com.farm.factory.manage.dao.impl.AnimalMtbDaoImpl;
import com.farm.factory.manage.dao.impl.BannerMtbDaoImpl;
import com.farm.factory.manage.dao.impl.ComponentMtbDaoImpl;
import com.farm.factory.manage.dao.impl.DetailMenuComponentMtbDaoImpl;
import com.farm.factory.manage.dao.impl.DetailMenuMtbDaoImpl;
import com.farm.factory.manage.dao.impl.FooterLinkMtbDaoImpl;
import com.farm.factory.manage.dao.impl.MenuMtbDaoImpl;
import com.farm.factory.manage.dao.impl.MerchantMtbDaoImpl;
import com.farm.factory.manage.dao.impl.PackageMenuMtbDaoImpl;
import com.farm.factory.manage.dao.impl.PackageMtbDaoImpl;
import com.farm.factory.manage.dao.impl.SubComponentMtbDaoImpl;
import com.farm.factory.manage.dao.impl.SubMenuMtbDaoImpl;

@Configuration
public class BizServiceConfig {

	@Bean
	MerchantMtbDao merchantMtbDao() {
		MerchantMtbDao merchantMtbDao = new MerchantMtbDaoImpl();
		return merchantMtbDao;
	}

	@Bean
	PackageMtbDao packageMtbDao() {
		PackageMtbDao packageMtbDao = new PackageMtbDaoImpl();
		return packageMtbDao;
	}

	@Bean
	PackageMenuMtbDao packageMenuMtbDao() {
		PackageMenuMtbDao packageMenuMtbDao = new PackageMenuMtbDaoImpl();
		return packageMenuMtbDao;
	}

	@Bean
	MenuMtbDao menuMtbDao() {
		MenuMtbDao menuMtbDao = new MenuMtbDaoImpl();
		return menuMtbDao;
	}

	@Bean
	SubMenuMtbDao subMenuMtbDao() {
		SubMenuMtbDao subMenuMtbDao = new SubMenuMtbDaoImpl();
		return subMenuMtbDao;
	}

	@Bean
	DetailMenuMtbDao detailMenuMtbDao() {
		DetailMenuMtbDao detailMenuMtbDao = new DetailMenuMtbDaoImpl();
		return detailMenuMtbDao;
	}

	@Bean
	ComponentMtbDao componentMtbDao() {
		ComponentMtbDao componentMtbDao = new ComponentMtbDaoImpl();
		return componentMtbDao;
	}

	@Bean
	SubComponentMtbDao subComponentMtbDao() {
		SubComponentMtbDao subComponentMtbDao = new SubComponentMtbDaoImpl();
		return subComponentMtbDao;
	}

	@Bean
	DetailMenuComponentMtbDao detailMenuComponentMtbDao() {
		DetailMenuComponentMtbDao detailMenuComponentMtbDao = new DetailMenuComponentMtbDaoImpl();
		return detailMenuComponentMtbDao;
	}
	
	@Bean
	BannerMtbDao bannerMtbDao() {
		BannerMtbDao bannerMtbDao = new BannerMtbDaoImpl();
		return bannerMtbDao;
	}
	
	@Bean
	FooterLinkMtbDao footerLinkMtbDao() {
		FooterLinkMtbDao footerLinkMtbDao = new FooterLinkMtbDaoImpl();
		return footerLinkMtbDao;
	}
	
	@Bean
	AnimalMtbDao animalMtbDao() {
		AnimalMtbDao animalMtbDao = new AnimalMtbDaoImpl();
		return animalMtbDao;
	}

}
