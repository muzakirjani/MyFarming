<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<html>
<head>
<link rel="icon" href="${contextPath}/images/common/favicon-64.png">
</head>

<body>
	<%@ include file="../jsp/header.jsp"%>

	<c:if test="${not empty SESSION_MERCHANT_BANNERS}">
		<div id="content-container" class="container-fluid">
			<div class="grid-card">
			<div class="row row-cols-1 row-cols-md-12 g-0">
				<div class="carousel">
					<div class="carousel-track-container">
						<div class="carousel-track">
							<c:forEach items="${SESSION_MERCHANT_BANNERS}" var="bannerVO">
								<div class="carousel-slide">
									${bannerVO.logo}
									<%-- <img src="${contextPath}/images/common/banner.png"> --%>
									<%-- <img src="${contextPath}/images/common/banner-2.png"> --%>
									<%-- <img src="${contextPath}/images/common/banner-3.png"> --%>

								</div>
							</c:forEach>
						</div>
					</div>
					<div class="carousel-nav">
						<c:forEach items="${SESSION_MERCHANT_BANNERS}" var="bannerVO">
							<c:choose>
								<c:when test="${bannerVO.priority=='1'}">
									<button class="carousel-dot active"></button>
								</c:when>
								<c:otherwise>
									<button class="carousel-dot"></button>
								</c:otherwise>
							</c:choose>
						</c:forEach>
					</div>
				</div>
				</div>
			</div>
		</div>
	</c:if>



	<c:if test="${not empty SESSION_PACKAGE_LIST}">

		<div id="content-container" class="container-fluid">
			<div class="grid-card">
				<div class="menu-heading">
					<c:out value="Packages" />
				</div>
				<div class="row row-cols-4 row-cols-md-6 g-2">
					<c:forEach items="${SESSION_PACKAGE_LIST}" var="packageVO">
						<div class="col"
							onclick="location.href='${contextPath}${packageVO.action}';">
							<div class="card">
								<img src="${SESSION_CMS_DOMAIN}${packageVO.logoPath}"
									class="card-img-top"
									onmouseover="this.src='${SESSION_CMS_DOMAIN}${packageVO.logoPath1}'"
									onmouseout="this.src='${SESSION_CMS_DOMAIN}${packageVO.logoPath}'">
								<div class="card-body">
									<p class="card-title">${packageVO.packageName}</p>
								</div>
							</div>
						</div>
					</c:forEach>
				</div>
			</div>
		</div>
	</c:if>

</body>
</html>