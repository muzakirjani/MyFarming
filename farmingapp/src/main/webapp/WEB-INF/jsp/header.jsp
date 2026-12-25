<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>

<jsp:useBean id="compUtil" class="com.farm.util.ComponentUtil" />

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<html>
<head>
<title>Farm Builder</title>
<link rel="icon" href="${contextPath}/images/common/favicon-64.png">
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<link rel="stylesheet" type="text/css" href="${contextPath}/css/bootstrap.min-5.3.3.css">
<link rel="stylesheet" type="text/css" href="${contextPath}/css/style.css" />
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css">
<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.5.1/jquery.min.js" charset="utf-8"></script>
<script type='text/javascript' src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script type='text/javascript' src="${contextPath}/js/banner.js"></script>
<script type="text/javascript">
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
</script>
</head>

<body>
	<nav class="navbar fixed-top navbar-expand-lg">
		<div class="header">
			<c:choose>
				<c:when test="${empty SESSION_MENU_LIST}">
					<div class="left">
						<a href="${contextPath}/app/v1/merchants"><img
							src="${contextPath}/images/common/2/icons8-merchant-64.png"
							class="header-img"></a>
					</div>
				</c:when>
				<c:otherwise>
					<div class="left-menu">
						<%@ include file="../jsp/side-menu.jsp"%>
					</div>
				</c:otherwise>
			</c:choose>
			<div class="top">
				<c:choose>
					<c:when test="${not empty SESSION_BREAD_CRUMB}">
						<span>${SESSION_BREAD_CRUMB}</span>
				</c:when>
					<c:otherwise>
			<h6>Farm Builder</h6>
			</c:otherwise>
				</c:choose>
			</div>
			<div class="top-right"></div>
			<div class="bottom-right">
			</div>
			<div class="bottom-middle">
				<%-- <c:if test="${not empty SESSION_BACK_ACTION}">
				<div class="header-back">
				<a href="${contextPath}${SESSION_BACK_ACTION}"><i class="bi bi-arrow-left-square"></i></a>
				</div>
				</c:if> --%>
			</div>
		</div>
	</nav>
</body>
</html>