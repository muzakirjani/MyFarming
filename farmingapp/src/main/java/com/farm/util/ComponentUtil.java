package com.farm.util;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.text.MessageFormat;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.farm.common.CommonUtil;
import com.farm.common.constants.CommonContants;
import com.farm.common.constants.SessionContants;
import com.farm.mapper.vo.ComponentVO;
import com.farm.mapper.vo.FooterLinkVO;
import com.farm.mapper.vo.SubComponentVO;
import com.farm.mapper.vo.SubMenuVO;

import jakarta.servlet.http.HttpServletRequest;

public class ComponentUtil {

	private static String escapeHtml(String value) {
		if (value == null) {
			return "";
		}
		return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;")
				.replace("'", "&#39;");
	}
	
	private static boolean isEmptyOrNull(String str) {
		return StringUtils.isBlank(str);
	}
	
	private String getContextPath(HttpServletRequest req) throws MalformedURLException {
		URL url = URI.create(req.getRequestURL().toString()).toURL();
		String contextPath = url.getProtocol() + "://" + url.getAuthority() + req.getContextPath();
		//System.out.println(req.getContextPath());
		//System.out.println(contextPath);
		return contextPath;
	}
	
	public String getLeftPanelComponent(SubMenuVO subMenuVO, HttpServletRequest req) {
		String contextPath;
		StringBuilder sb = new StringBuilder();
		try {
			contextPath = getContextPath(req);
			sb.append("<input class=\"input\" name=\"tabs\" type=\"radio\"/>");
			sb.append("<label class=\"label\" style=\"border-radius: .25rem 0rem 0rem 0rem\" ");
			sb.append("onclick='location.href=\"" + contextPath + subMenuVO.getAction() + "\"'>" + subMenuVO.getSubMenuName() + "</label>");
		  //sb.append("<div class=\"panel\"></div>");
			//System.out.println("getLeftPanelComponent: " + contextPath+ subMenuVO.getAction());
			//System.out.println(sb.toString());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
	
	public String getRightPanelComponent(SubMenuVO subMenuVO, HttpServletRequest req) {
		String contextPath;
		StringBuilder sb = new StringBuilder();
		try {
			contextPath = getContextPath(req);
			sb.append("<input class=\"input\" name=\"tabs\" type=\"radio\" checked/>");
			sb.append("<label class=\"label\" style=\"border-radius: .25rem\" ");
			sb.append("onclick='location.href=\"" + contextPath + subMenuVO.getAction() + "\"'> + " + subMenuVO.getSubMenuName() + "</label>");
		  //sb.append("<div class=\"panel\"></div>");
			//System.out.println("getRightPanelComponent: "+contextPath+ subMenuVO.getAction());
			//System.out.println(sb.toString());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
	
	public static String getTableComponent(ComponentVO componentVO) {
		
		String jspTags = CommonUtil.EMPTY;
		StringBuilder sb = new StringBuilder();
		if (null != componentVO && !CommonUtil.isEmptyOrNull(componentVO.getCompType()) && !componentVO.getCompType().equalsIgnoreCase(CommonUtil.BUTTON)) {
			String hiddenFields = "date,fromDate,toDate";
			String display = "block";
			
			if(isEmptyOrNull(componentVO.getValue())) {
				if(hiddenFields.contains(componentVO.getCompId())) {
					display = "none";
				}
			}
			sb.append("<div id=\"div_"+componentVO.getCompId()+"\" style=\"display:"+display+";\" >");
			
			sb.append("<div class=\"row py-1\" >");
			sb.append("<div class=\"col-4\" align=\"right\">");
			sb.append("<label for=\""+escapeHtml(componentVO.getCompId())+"\">"+escapeHtml(componentVO.getCompName()));
			if (null != componentVO.getRequired() && componentVO.getRequired()) {
				sb.append("<span class=\"title-tip title-tip-up\" title=\""+escapeHtml(componentVO.getToolTip())+"\"><span class=\"required\">*</span></span>");
			}
			sb.append("</label>");
			sb.append("</div>");
			sb.append("<div class=\"col-8\" >");
			sb.append(getComponent(componentVO));
			sb.append("</div></div></div>");
			//System.out.println(sb.toString());
			
			jspTags = sb.toString();
		}
		
		return jspTags;
	}
	
	public static String getComponent(ComponentVO componentVO) {
	
		String jspTags = CommonUtil.EMPTY;
		ComponentUtil util = new ComponentUtil();
		if (null != componentVO && !CommonUtil.isEmptyOrNull(componentVO.getCompType())) {
			String compType = componentVO.getCompType();
			if (compType.equalsIgnoreCase(CommonUtil.HIDDEN)) {
				jspTags = util.getHiddenComponent(componentVO);
			} else if (compType.equalsIgnoreCase(CommonUtil.TEXT)) {
				jspTags = util.getTextComponent(componentVO);
			} else if (compType.equalsIgnoreCase(CommonUtil.TEXT_AREA)) {	
				jspTags = util.getTextAreaComponent(componentVO);
			} else if (compType.equalsIgnoreCase(CommonUtil.DROP_DOWN)) {
				jspTags = util.getDropDownComponent(componentVO);
			} else if (compType.equalsIgnoreCase(CommonUtil.CHECK_BOX)) {

			} else if (compType.equalsIgnoreCase(CommonUtil.RADIO)) {

			} else if (compType.equalsIgnoreCase(CommonUtil.DATE)) {
				jspTags = util.getDateComponent(componentVO);
			} else if (compType.equalsIgnoreCase(CommonUtil.IMAGE)) {
				jspTags = util.getTextComponent(componentVO);
			}
		}
		return jspTags;
	}
	
	public static String getOnlyButtonComponent(ComponentVO componentVO) {
		
		String jspTags = CommonUtil.EMPTY;
		if (null != componentVO && !CommonUtil.isEmptyOrNull(componentVO.getCompType())) {
			String compType = componentVO.getCompType();
			if (compType.equalsIgnoreCase(CommonUtil.BUTTON)) {
				StringBuilder sb = new StringBuilder();
				sb.append("<input id=\""+escapeHtml(componentVO.getCompId())+"\" type=\""+escapeHtml(componentVO.getActionType())+"\" ");
				sb.append("class=\"btn btn-primary px-1 py-1 fs-6 me-3\" value=\""+escapeHtml(componentVO.getCompName())+"\"");
				sb.append("/>");
				jspTags = sb.toString();
			}
		}
		return jspTags;
	}
	
	public String getTextAreaComponent(ComponentVO componentVO) {

		StringBuilder sb = new StringBuilder();
		sb.append("<div class=\"form-group col-md-6\">");
		sb.append("<textarea id=\""+escapeHtml(componentVO.getCompId())+"\" name=\""+escapeHtml(componentVO.getCompId())+"\" rows=\"3\" ");
		sb.append("class=\"form-control col-md-6 \" ");
		if (!isEmptyOrNull(componentVO.getPlaceHolder())) {
			sb.append(" placeholder=\"" + escapeHtml(componentVO.getCompName()) + "\"");
		}
		if (!isEmptyOrNull(componentVO.getMinlength())) {
			sb.append(" minlength=\"" + escapeHtml(componentVO.getMinlength()) + "\"");
		}
		if (!isEmptyOrNull(componentVO.getMaxlength())) {
			sb.append(" maxlength=\"" + escapeHtml(componentVO.getMaxlength()) + "\"");
		}
		if (!isEmptyOrNull(componentVO.getRegex()) && !isEmptyOrNull(componentVO.getHint())) {
			sb.append(" pattern=\"" + escapeHtml(componentVO.getRegex()) + "\"");
			sb.append(" title=\"" + escapeHtml(componentVO.getHint()) + "\"");
		}
		if (Boolean.TRUE.equals(componentVO.getRequired())) {
			sb.append(" required");
		}
		sb.append(">");
		if(!isEmptyOrNull(componentVO.getValue())){
		sb.append(escapeHtml(componentVO.getValue()));
		}
		sb.append("</textarea></div>");
		//System.out.println(sb.toString());
		return sb.toString();
	}

	public String getHiddenComponent(ComponentVO componentVO) {

		StringBuilder sb = new StringBuilder();
		sb.append("<input id=\"" + escapeHtml(componentVO.getCompId()) + "\" name=\"" + escapeHtml(componentVO.getCompId()) + "\" ");
		sb.append("type=\"" + escapeHtml(componentVO.getCompType()) + "\" value=\"" + escapeHtml(componentVO.getValue()) + "\"  />");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	public String getTextComponent(ComponentVO componentVO) {

		StringBuilder sb = new StringBuilder();
		sb.append("<div class=\"form-group col-md-6\">");
		sb.append("<input id=\""+escapeHtml(componentVO.getCompId())+"\" name=\""+escapeHtml(componentVO.getCompId())+"\" type=\""+escapeHtml(componentVO.getCompType())+"\" ");
		sb.append("class=\"form-control col-md-6 \" ");
		if (!isEmptyOrNull(componentVO.getPlaceHolder())) {
			sb.append("placeholder=\"" + escapeHtml(componentVO.getCompName()) + "\" ");
		}
		if (!isEmptyOrNull(componentVO.getMinlength())) {
			sb.append("minlength=\"" + escapeHtml(componentVO.getMinlength()) + "\" ");
		}
		if (!isEmptyOrNull(componentVO.getMaxlength())) {
			sb.append("maxlength=\"" + escapeHtml(componentVO.getMaxlength()) + "\" ");
		}
		if (!isEmptyOrNull(componentVO.getRegex()) && !isEmptyOrNull(componentVO.getHint())) {
			sb.append("pattern=\"" + escapeHtml(componentVO.getRegex()) + "\" ");
			sb.append("title=\"" + escapeHtml(componentVO.getHint()) + "\" ");
		}
		if(!isEmptyOrNull(componentVO.getValue())){
			sb.append("value=\"" + escapeHtml(componentVO.getValue()) + "\" ");
		}
		if (Boolean.TRUE.equals(componentVO.getRequired())) {
			sb.append("required ");
		}
		if (null != componentVO.getDisabled() && componentVO.getDisabled()) {
			sb.append("readonly ");
		}
		sb.append("/></div>");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	public String getDropDownComponent(ComponentVO componentVO) {

		StringBuilder sb = new StringBuilder();
		sb.append("<div class=\"form-group col-md-6\">");
		sb.append("<select id=\""+escapeHtml(componentVO.getCompId())+"\" name=\""+escapeHtml(componentVO.getCompId())+"\" class=\"form-select\"");
		if (Boolean.TRUE.equals(componentVO.getRequired())) {
			sb.append(" required");
		}
		sb.append(">");
		List<SubComponentVO> subComponentVOs = componentVO.getSubComponentVOs();

		if (subComponentVOs != null && !subComponentVOs.isEmpty()) {
			for (SubComponentVO subComponentVO : subComponentVOs) {
				String subCompId = isEmptyOrNull(subComponentVO.getSubCompId())?"":subComponentVO.getSubCompId().trim();
				String value = !CommonUtil.isEmptyOrNull(componentVO.getValue()) ? componentVO.getValue() : "";
				String selected = subCompId.equals(value) ? " selected " : "";
				String disabled = subComponentVO.getDisabled() != null && subComponentVO.getDisabled() ? " readonly " : "";
				sb.append("<option value=\"" + escapeHtml(subCompId) + "\" " + selected + disabled + " >"
						+ escapeHtml(subComponentVO.getSubCompName()) + "</option>");
			}
			sb.append("</select></div>");
		}
		//System.out.println(sb.toString());
		return sb.toString();
	}

	public String getDateComponent(ComponentVO componentVO) {

		/*
		 * String hiddenFields = "date,fromDate,toDate"; String display = "block";
		 * 
		 * if(isEmptyOrNull(componentVO.getValue())) {
		 * if(hiddenFields.contains(componentVO.getCompId())) { display = "none"; } }
		 */
		
		StringBuilder sb = new StringBuilder();
		sb.append("<div class=\"form-group col-md-6\">");
		sb.append("<input id=\""+escapeHtml(componentVO.getCompId())+"\" name=\""+escapeHtml(componentVO.getCompId())+"\" type=\""+escapeHtml(componentVO.getCompType())+"\" ");
		sb.append(" class=\"form-control col-md-6\"");
		if (!isEmptyOrNull(componentVO.getPlaceHolder())) {
			sb.append(" placeholder=\"" + escapeHtml(componentVO.getCompName()) + "\"");
		}
		if (!isEmptyOrNull(componentVO.getRegex())) {
			sb.append(" pattern=\"" + escapeHtml(componentVO.getRegex()) + "\"");
		}
		if (!isEmptyOrNull(componentVO.getHint())) {
			sb.append(" title=\"" + escapeHtml(componentVO.getHint()) + "\"");
		}
		if(!isEmptyOrNull(componentVO.getValue())){
		sb.append(" value=\"" + escapeHtml(componentVO.getValue()) + "\"");
		}
		if (Boolean.TRUE.equals(componentVO.getRequired())) {
			sb.append(" required");
		}
		sb.append("/></div>");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	public String getButtonComponent(ComponentVO componentVO) {

		StringBuilder sb = new StringBuilder();
		sb.append("<input id=\""+componentVO.getCompId()+"\" type=\""+componentVO.getActionType()+"\" ");
		sb.append("class=\"btn btn-primary\" value=\""+componentVO.getCompName()+"\"");
		sb.append("/>");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	public String getImageButtonComponent(ComponentVO componentVO, HttpServletRequest req) {

		String contextPath;
		StringBuilder sb = new StringBuilder();
		try {
		contextPath = getContextPath(req);
		sb.append("<button id=\""+componentVO.getCompId()+"\" ");
		sb.append("class=\"btn btn-light pull-right \" ");
		if(!isEmptyOrNull(componentVO.getActionType()) && "FUNCTION".equalsIgnoreCase(componentVO.getActionType())) {
			sb.append("onclick=\""+componentVO.getAction()+"\" ");
		} else if(!isEmptyOrNull(componentVO.getActionType()) && "SERVICE".equalsIgnoreCase(componentVO.getActionType())) {
			sb.append("onclick='location.href=\""+contextPath + componentVO.getAction()+"\"\' ");
		} else if(!isEmptyOrNull(componentVO.getActionType()) && "COLLAPSE".equalsIgnoreCase(componentVO.getActionType())) {
			sb.append("data-bs-toggle=\"collapse\" data-bs-target=\"#collapseCustom\" aria-expanded=\"false\" aria-controls=\"collapseCustom\" ");
		} else if(!isEmptyOrNull(componentVO.getActionType()) && "ADDNEW".equalsIgnoreCase(componentVO.getActionType())) {
			String action = (String) req.getSession().getAttribute("SESSION_ADD_NEW");
			sb.append("onclick='location.href=\""+contextPath+action+"\"\' ");
		}
		sb.append("><img src=\""+contextPath+componentVO.getLogoPath()+"\"> "+(!isEmptyOrNull(componentVO.getCompName())? componentVO.getCompName():"") + " ");
		sb.append("</button>");
		//System.out.println(sb.toString());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
	
	public String getThreeDotComponent(ComponentVO componentVO, HttpServletRequest req, String action) {

		String contextPath;
		StringBuilder sb = new StringBuilder();
		try {
		contextPath = getContextPath(req);
		sb.append("<div class=\"dropdown ms-auto\">");
		//fas fa-ellipsis-vertical
		sb.append("<i class=\"fas fa-ellipsis\" data-bs-toggle=\"dropdown\" aria-expanded=\"false\"></i>");
		sb.append("<ul class=\"dropdown-menu\">");
		List<SubComponentVO> subComponentVOs = componentVO.getSubComponentVOs();
		System.out.println("componentVO.Action:++++ "+action);
		componentVO.setAction(action);
		Object configuredSecretKey = req.getServletContext().getAttribute("farm.secret.key");
		if (!(configuredSecretKey instanceof String secretKey) || isEmptyOrNull(secretKey)) {
			throw new IllegalStateException("FARM_SECRET_KEY must be configured before rendering animal actions.");
		}
		if (subComponentVOs != null && !subComponentVOs.isEmpty()) {
			for (SubComponentVO subComponentVO : subComponentVOs) {
				
				String[] arr = action.split(CommonContants.DOUBLE_UNDER_SQUARE);
				
				String subMenuId = arr[1].replace("SUMMARY", subComponentVO.getSubCompId().toUpperCase());
				String ss =CommonUtil.getEncryptedData(subMenuId, CommonUtil.convertToCamelCase(subComponentVO.getSubCompId()), secretKey);  
				String aa = MessageFormat.format(subComponentVO.getAction(), arr[0],ss, arr[2]);
				sb.append("<li onclick='location.href=\"" + contextPath + aa + "\"'>");
				sb.append("<span class=\"dropdown-item\">");
				sb.append("<i class=\"" + subComponentVO.getLogoPath() + "\"></i>" + subComponentVO.getSubCompName());
				sb.append("</span></li>");
			}
		}
		sb.append("</ul></div>");
		//System.out.println(sb.toString());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
	
	public String getbreadcrumbComponent(String pack, String menu, String subMenu) {

		StringBuilder sb = new StringBuilder();
		sb.append("<nav aria-label=\"breadcrumb\" >");
		sb.append("<ol class=\"breadcrumb\" >");
		if(!isEmptyOrNull(pack)) {
			sb.append("<li class=\"breadcrumb-item\"></li>");
			sb.append("<li class=\"breadcrumb-item\">"+pack+"</li>");
		}
			if(!isEmptyOrNull(menu)) {
				sb.append("<li class=\"breadcrumb-item\">"+menu+"</li>");
				if(!isEmptyOrNull(subMenu)) {
					sb.append("<li class=\"breadcrumb-item\">"+subMenu+"</li>");
				}
		}
		sb.append("</ol></nav>");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	public String getViewComponent(ComponentVO componentVO) {

		String jspTags = CommonUtil.EMPTY;
		ComponentUtil util = new ComponentUtil();

		if (null != componentVO && !CommonUtil.isEmptyOrNull(componentVO.getCompType())) {
			if (componentVO.getCompType().equalsIgnoreCase(CommonUtil.HIDDEN)) {
				jspTags = util.getHiddenComponent(componentVO);

			} else if (!componentVO.getCompType().equalsIgnoreCase(CommonUtil.BUTTON)) {
				StringBuilder sb = new StringBuilder();
				sb.append("<tr><td width = 40%>");
				sb.append(escapeHtml(componentVO.getCompName()));
				sb.append("</td><td>" + escapeHtml(componentVO.getValue()) + "</td></tr>");
				//System.out.println(sb.toString());
				jspTags = sb.toString();
			}
		}

		return jspTags;
	}
	
	public String getFooterComponent(HttpServletRequest req, List<FooterLinkVO> list) {

		String contextPath;
		StringBuilder sb = new StringBuilder();

		try {
			contextPath = getContextPath(req);
			
			int count = 12/list.size();
			
			sb.append("<div class=\"row\">");
			for (FooterLinkVO vo : list) {
				
				if(vo.getMenuId().equals("MORE")) {
					
					sb.append("<div class=\"col-"+count+"\">");
					sb.append("<div class=\"col-md-12\">");
					
					sb.append("<div class=\"dropup ms-auto\">");
					sb.append("<i data-bs-toggle=\"dropdown\" aria-expanded=\"false\"><img src=\"" + contextPath + vo.getLogoPath() + "\"></i>");
					sb.append("<ul class=\"dropdown-menu\">");
					List<FooterLinkVO> morefooterLinkVOs = (List<FooterLinkVO>) req.getSession().getAttribute(SessionContants.SESSION_MORE_FOOTER_LIST);
					for (FooterLinkVO footerLinkVO : morefooterLinkVOs) {
						
						if(footerLinkVO.getActionType().equals("SERVICE")) {
							sb.append("<li onclick='location.href=\"" + contextPath + footerLinkVO.getAction() + "\"' >");	
						}else {
							sb.append("<li onclick=\"window.open('"+footerLinkVO.getAction()+"', '_blank')\">");	
						}
						
						sb.append("<span class=\"dropdown-item\">");
						sb.append("<i><img src=\"" + contextPath + footerLinkVO.getLogoPath() + "\"></i>" + footerLinkVO.getMenuName());
						sb.append("</span></li>");
					}
					sb.append("</ul></div>");
					
					sb.append("</div>");
					sb.append("<div class=\"col-md-12\">");
					sb.append(vo.getMenuName());
					sb.append("</div>");
					sb.append("</div>");
					
				}else {
					sb.append("<div class=\"col-"+count+"\">");
					sb.append("<div class=\"col-md-12\">");
					sb.append("<a href=\"" + contextPath + vo.getAction() + "\">");
					sb.append("<img src=\"" + contextPath + vo.getLogoPath() + "\">");
					sb.append("</a>");
					sb.append("</div>");
					sb.append("<div class=\"col-md-12\">");
					sb.append(vo.getMenuName());
					sb.append("</div>");
					sb.append("</div>");	
				}
				
				
				
				
			}
			sb.append("</div>");

			// System.out.println(sb.toString());
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
	
}
