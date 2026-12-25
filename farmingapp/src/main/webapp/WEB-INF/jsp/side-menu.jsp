<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%-- <jsp:useBean id="compUtil" class="com.farm.util.ComponentUtil" /> --%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<html>
<head>
<%-- <link rel="stylesheet" type="text/css"
	href="${contextPath}/css/style.css" /> --%>
<%-- <link rel="stylesheet" type="text/css"
	href="${contextPath}/css/side-menu.css" /> --%>
<link rel="stylesheet" type="text/css"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.1/css/all.min.css">
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css">
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.5.1/jquery.min.js"
	charset="utf-8"></script>

<!-- <script type="text/javascript">
	$(document).ready(function() {
		//jquery for toggle sub menus
		$('.sub-btn').click(function() {
			$(this).next('.sub-menu').slideToggle();
			$(this).find('.dropdown').toggleClass('rotate');
		});

		//jquery for expand and collapse the sidebar
		$('.menu-btn').click(function() {
			$('.side-bar').addClass('active');
			$('.menu-btn').css("visibility", "hidden");
		});

		$('.close-btn').click(function() {
			$('.side-bar').removeClass('active');
			$('.menu-btn').css("visibility", "visible");
		});
		$('.main').click(function() {
			$('.side-bar').removeClass('active');
			$('.menu-btn').css("visibility", "visible");
		});

	});
</script> -->
</head>
<body>
	<%-- <c:if test="${not empty SESSION_BREAD_CRUMB}">
		<div class="header-breadcrumb">${SESSION_BREAD_CRUMB}</div>
		<div class="header-breadcrumb-back">
			<i class="fas fa-long-arrow-alt-left" onclick="location.href='${contextPath}${SESSION_BACK_ACTION}'"></i>
		</div>
	</c:if> --%>
	<c:if test="${not empty SESSION_MENU_LIST}">
		<div class="menu-btn">
			<i class="fas fa-bars"></i>
		</div>

		<%-- <div class="home-btn">
			<c:forEach items="${SESSION_MENU_LIST}" var="menuCategoryVO">
				<c:choose>
					<c:when test="${menuCategoryVO.priority==1}">
						<div class="item">
							<a href="${contextPath}${menuCategoryVO.action}"><img src="${contextPath}${menuCategoryVO.logoPath1}" class="home-img">
							<i class="bi-house-door"></i></a>
						</div>
					</c:when>
				</c:choose>
			</c:forEach>
		</div> --%>

		<div class="side-bar">
			<div class="close-btn">
				<i class="fas fa-bars"></i>
			</div>
			<div class="menu">
				<c:forEach items="${SESSION_SIDE_MENU_LIST}" var="menuCategoryVO">
					<c:choose>
						<c:when test="${menuCategoryVO.priority == 1}">
							<div class="item">
								<a href="${contextPath}${menuCategoryVO.action}"><img
									src="${contextPath}${menuCategoryVO.logoPath}" class="menu-img">${menuCategoryVO.subCompName}</a>
							</div>
						</c:when>
						<c:otherwise>
							<c:if test="${not empty menuCategoryVO.menuVOs}">
								<div class="item">
									<a class="sub-btn"><img
										src="${contextPath}${menuCategoryVO.logoPath}"
										class="menu-img">${menuCategoryVO.subCompName}<i
										class="fas fa-angle-right dropdown"></i></a>

									<div class="sub-menu">
										<c:forEach items="${menuCategoryVO.menuVOs}" var="menuVO2">
											<a href="${contextPath}${menuVO2.action}"><img
												src="${contextPath}${menuVO2.logoPath1}" class="menu-img">${menuVO2.menuName}</a>
										</c:forEach>
									</div>
								</div>
							</c:if>
						</c:otherwise>
					</c:choose>
				</c:forEach>
			</div>
		</div>
	</c:if>


</body>
</html>