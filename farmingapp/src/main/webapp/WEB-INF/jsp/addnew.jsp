<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<c:set var="menuUid" value="${SESSION_SEL_MENU_UID}" />
<c:set var="map" value="${SESSION_SUB_MENU_MAP}" />
<c:set var="subMenuVOs" value="${map[menuUid]}" />
<c:set var="tempSubMenuVOs" value="${map[menuUid]}" />
<html>
<head>
<link rel="stylesheet" type="text/css" href="${contextPath}/css/bootstrap.min-5.3.3.css">
<link rel="stylesheet" type="text/css" href="${contextPath}/css/style.css" />

<link rel="icon" href="${contextPath}/images/common/favicon-64.png">
</head>

<body>

	<%@ include file="../jsp/header.jsp"%>

	<div class="main">

		<c:if test="${not empty tempSubMenuVOs}">
			<c:forEach items="${tempSubMenuVOs}" var="tempSubMenuVO">
				<c:choose>
					<c:when test="${tempSubMenuVO.priority==1}">
						<c:set var="SESSION_BACK_ACTION" value="${tempSubMenuVO.action}"
							scope="session" />
					</c:when>
				</c:choose>
			</c:forEach>
		</c:if>

		<c:if test="${not empty subMenuVOs}">
			<c:forEach items="${subMenuVOs}" var="subMenuVO">
				<c:if test="${subMenuVO.priority==2}">
					<!-- ADD start -->
					<c:forEach items="${subMenuVO.detailMenuVOs}" var="detailMenuVO">
						<c:choose>
							<c:when test="${detailMenuVO.priority==1}">
								<!-- ADDNEW_FORM start -->
								<div id="addNewForm" style="display: block;">
									<div class="container-fluid px-1">
										<div class="grid-card px-1 py-1">
											<div class="row">
												<form name="addNewForm"
													action="${pageContext.request.contextPath}${detailMenuVO.action}"
													method=POST>
													<c:if test="${not empty detailMenuVO.componentVOs}">
														<c:forEach items="${detailMenuVO.componentVOs}"
															var="componentVO">
																		${compUtil.getTableComponent(componentVO)}	
																	</c:forEach>
														<div class="row py-1">
															<div class="col-4"></div>
															<div class="col-6" align="center">
																<c:forEach items="${detailMenuVO.componentVOs}"
																	var="componentVO"> ${compUtil.getOnlyButtonComponent(componentVO)}
																		</c:forEach>
															</div>
															<div class="col-2"></div>
														</div>
													</c:if>
													<input type="hidden" name="menuUid" value="${menuUid}" />
													<input type="hidden" name="subMenuId" value="${subMenuVO.subMenuId}" /> 
													<input type="hidden" name="merchantUid" value="${SESSION_MERCHANT_UID}" /> 
													<input type="hidden" name="packageUid" value="${SESSION_PACKAGE_UID}" />
												</form>
											</div>
										</div>
									</div>
								</div>
								<!-- ADDNEW_FORM end -->
							</c:when>
							<c:when test="${detailMenuVO.priority==2}">
								<!-- ADDNEW_NOTE start -->
								<div id="addNewNote" style="display: block;">
									<div class="container-fluid px-1">
										<div class="grid-card ${SESSION_SUBMIT_STATUS} bg-opacity-10 px-1 py-1">
											<div class="row ">
												<c:if test="${not empty detailMenuVO.componentVOs}">
													<c:forEach items="${detailMenuVO.componentVOs}"
														var="componentVO">
														<c:choose>
															<c:when test="${componentVO.compType=='note'}">
																<div class="col-1" align="right">
																	<i class="${componentVO.logoPath}"></i>
																</div>
																<div class="col-11">${componentVO.compName}</div>
															</c:when>
															<c:otherwise>
															</c:otherwise>
														</c:choose>
													</c:forEach>
												</c:if>
											</div>
										</div>
									</div>
								</div>
								<!-- ADDNEW_NOTE end -->
							</c:when>

						</c:choose>
					</c:forEach>
					<!-- ADD end -->
				</c:if>
			</c:forEach>

		</c:if>
	</div>
	<%@ include file="../jsp/side-menu.jsp"%>

	<%@ include file="../jsp/footer.jsp"%>
</body>
</html>