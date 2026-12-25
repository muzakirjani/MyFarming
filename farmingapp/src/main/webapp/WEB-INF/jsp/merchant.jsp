<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<html>
<head>
<link rel="icon" href="${contextPath}/images/common/favicon-64.png">
</head>

<body>
	<%@ include file="../jsp/header.jsp"%>

	<c:if test="${not empty SESSION_MERCHANT_LIST}">

		<div id="content-container" class="container-fluid">
			<div class="grid-card">
				<div class="menu-heading">
					<c:out value="Merchants" />
				</div>
				<div class="row row-cols-4 row-cols-md-6 g-2">
					<c:forEach items="${SESSION_MERCHANT_LIST}" var="merchantVO">
						<div class="col" onclick="location.href='${contextPath}${merchantVO.action}';">
							<div class="card">
								<img src="${SESSION_CMS_DOMAIN}${merchantVO.logoPath}"
									class="card-img-top"
									onmouseover="this.src='${SESSION_CMS_DOMAIN}${merchantVO.logoPath1}'"
									onmouseout="this.src='${SESSION_CMS_DOMAIN}${merchantVO.logoPath}'">
								<div class="card-body">
									<p class="card-title">${merchantVO.merchantName}</p>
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