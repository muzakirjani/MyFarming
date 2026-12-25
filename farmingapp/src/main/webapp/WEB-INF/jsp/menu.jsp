<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<html>
<head>
<link rel="icon" href="${contextPath}/images/common/favicon-64.png">

</head>

<body>
	<%@ include file="../jsp/header.jsp"%>
	<div class="main">

		<c:if test="${not empty SESSION_PACKAGE_BANNERS}">
			<div id="content-container" class="container-fluid">
				<div class="grid-card">
					<div class="row row-cols-1 row-cols-md-12 g-2">
						<div class="carousel">
							<div class="carousel-track-container">
								<div class="carousel-track">
									<c:forEach items="${SESSION_PACKAGE_BANNERS}" var="bannerVO">
										<div class="carousel-slide">
										${bannerVO.logo}
										<%-- <img src="${contextPath}/images/common/banner-2.png"> --%>
										</div>
									</c:forEach>
								</div>
							</div>
							<div class="carousel-nav">
								<c:forEach items="${SESSION_PACKAGE_BANNERS}" var="bannerVO">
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

		<c:if test="${not empty SESSION_MENU_LIST}">

			<div id="content-container" class="container-fluid">

				<c:forEach items="${SESSION_MENU_LIST}" var="menuCategoryVO">
					<c:if test="${not empty menuCategoryVO.menuVOs}">
						<c:choose>
							<c:when test="${menuCategoryVO.priority != 1}">
								<div class="grid-card">
									<div class="menu-heading">
										<c:out value="${menuCategoryVO.subCompName}" />
									</div>
									<div class="row row-cols-4 row-cols-md-6 g-2">
										<c:forEach items="${menuCategoryVO.menuVOs}" var="menuVO">
											<div class="col-md-custom"
												onclick="location.href='${contextPath}${menuVO.action}';">
												<div class="card">
													<img src="${contextPath}${menuVO.logoPath}"
														class="card-img-top"
														onmouseover="this.src='${contextPath}${menuVO.logoPath1}'"
														onmouseout="this.src='${contextPath}${menuVO.logoPath}'">
													<div class="card-body">
														<p class="card-title">${menuVO.menuName}</p>
													</div>
												</div>
											</div>
										</c:forEach>
									</div>
								</div>
							</c:when>
						</c:choose>

					</c:if>
				</c:forEach>
			</div>
		</c:if>



	</div>
	<c:if test="${not empty SESSION_MENU_LIST}">
		<%@ include file="../jsp/side-menu.jsp"%>
	</c:if>
	
	<c:if test="${not empty SESSION_FOOTER_LIST}">
	<%@ include file="../jsp/footer.jsp"%>
	</c:if>
	
</body>
</html>