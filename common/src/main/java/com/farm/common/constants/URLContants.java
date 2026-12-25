package com.farm.common.constants;

public interface URLContants {

	// COMMON
	public static final String ALL = "*";
	public static String VERSION = "${farm.url.version}";

	public static final String MERCHANTS = "/merchants";
	public static final String PACKAGES = "/packages";

	public static final String MENUS = "/menus";
	public static final String SUB_MENUS = "/submenus";
	public static final String DETAIL_MENUS = "/detailmenus";

	public static final String COMPONENTS = "/components";
	public static final String SUB_COMPONENTS = "/subcomponents";
	
	public static final String BANNERS = "/banners";
	public static final String TYPE = "/type";
	
	public static final String FOOTER_LINKS = "/footerlinks";

	public static final String SEARCH = "/search";
	public static final String EDIT = "/edit";
	public static final String DELETE = "/delete";
	public static final String VIEW = "/view";
	public static final String ANIMALS = "/animals";

	public static final String UNIQUE = "/unique";
	public static final String MAPPING = "/mapping";

	public static final String PATH_MERCHANT_UID = "/{merchant-uid}";
	public static final String PATH_PACKAGE_UID = "/{package-uid}";
	public static final String PATH_MENU_UID = "/{menu-uid}";
	public static final String PATH_SUB_MENU_UID = "/{sub-menu-uid}";
	public static final String PATH_SUB_MENU_ID = "/{sub-menu-id}";
	public static final String PATH_DETAIL_MENU_UID = "/{detail-menu-uid}";
	public static final String PATH_COMPONENT_UID = "/{component-uid}";
	public static final String PATH_ANIMAL_UID = "/{animal-uid}";
	public static final String PATH_BANNER_UID = "/{banner-uid}";
	public static final String PATH_TYPE = "/{type}";

	public static final String UID = "/{uid}";
	public static final String ID = "/{id}";

	// API
	public static final String API_BASE_URL = "/api/" + VERSION;

	// APP
	public static final String APP_BASE_URL = "/app/" + VERSION;
	public static final String CONN = "/conn";
	public static final String LOGIN = "/login";
	public static final String VALIDATE_LOGIN = "/validate-login";
	public static final String SUMMARY = "/summary";

	public static final String PAGE_CONN = "connection";
	public static final String PAGE_LOGIN = "login";
	public static final String PAGE_HEADER = "header";
	public static final String PAGE_MERCHANT = "merchant";
	public static final String PAGE_PACKAGE = "package";
	public static final String PAGE_MENU = "menu";
	public static final String PAGE_HOME = "home";
	public static final String PAGE_DASHBOARD = "dashboard";
	public static final String PAGE_SUMMARY = "summary";
	public static final String PAGE_ADD_NEW = "addnew";
	public static final String PAGE_EDIT = "edit";
	public static final String PAGE_DELETE = "delete";
	public static final String PAGE_VIEW = "view";
}
