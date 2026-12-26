<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<c:set var="contextReq" value="${pageContext.request}" />
<c:set var="menuUid" value="${SESSION_SEL_MENU_UID}" />
<c:set var="map" value="${SESSION_SUB_MENU_MAP}" />
<c:set var="subMenuVOs" value="${map[menuUid]}" />
<c:set var="tempSubMenuVOs" value="${map[menuUid]}" />

<html>
<head>
<link rel="icon" href="${contextPath}/images/common/favicon-64.png">
</head>

<head>

<!-- Bootstrap 5 CSS -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/5.3.0/css/bootstrap.min.css">
<!-- Data Table CSS -->
<link rel='stylesheet'
	href='https://cdn.datatables.net/1.13.5/css/dataTables.bootstrap5.min.css'>
<!-- Font Awesome CSS -->
<link rel='stylesheet'
	href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.6.3/css/font-awesome.min.css'>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />
<!-- jQuery -->
<script src='https://code.jquery.com/jquery-3.7.0.js'></script>
<!-- Data Table JS -->
<script
	src='https://cdn.datatables.net/1.13.5/js/jquery.dataTables.min.js'></script>
<script
	src='https://cdn.datatables.net/responsive/2.1.0/js/dataTables.responsive.min.js'></script>
<script
	src='https://cdn.datatables.net/1.13.5/js/dataTables.bootstrap5.min.js'></script>


<script src="${contextPath}/js/template.js" type='text/javascript'></script>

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
					<c:when test="${tempSubMenuVO.priority==2}">
						<c:set var="SESSION_ADD_NEW" value="${tempSubMenuVO.action}"
							scope="session" />
					</c:when>
				</c:choose>
			</c:forEach>
		</c:if>

		<c:if test="${not empty subMenuVOs}">
			<c:forEach items="${subMenuVOs}" var="subMenuVO">
				<c:if test="${subMenuVO.priority==1}">
					<!-- SUMMARY start -->
					<c:forEach items="${subMenuVO.detailMenuVOs}" var="detailMenuVO">
						<c:choose>
							<c:when test="${detailMenuVO.priority==4}">
								<!-- BANNER start -->
								<div id="banner" style="display: block";>
									<c:if test="${not empty SESSION_MENU_BANNERS}">
										<div id="content-container" class="container-fluid px-1">
											<div class="grid-card">
												<div class="row row-cols-1 row-cols-md-12 g-2">
													<div class="carousel">
														<div class="carousel-track-container">
															<div class="carousel-track">
																<c:forEach items="${SESSION_MENU_BANNERS}"
																	var="bannerVO">
																	<div class="carousel-slide">
																		${bannerVO.logo}
																		<%-- <img src="${contextPath}/images/common/banner-2.png"> --%>
																	</div>
																</c:forEach>
															</div>
														</div>
														<div class="carousel-nav">
															<c:forEach items="${SESSION_MENU_BANNERS}" var="bannerVO">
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
								</div>
								<!-- BANNER end -->
							</c:when>
							<c:when test="${detailMenuVO.priority==1}">
								<!-- SEARCH_FORM start -->
								<div id="customSearch" style="display: none";>
									<div class="container-fluid px-1">
										<div class="grid-card px-1 py-1">
											<div class="row">
												<form name="searchForm"
													action="${pageContext.request.contextPath}${detailMenuVO.action}"
													method=POST>
													<c:if test="${not empty detailMenuVO.componentVOs}">
														<c:forEach items="${detailMenuVO.componentVOs}" var="componentVO">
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
													<input type="hidden" name="subMenuId"
														value="${subMenuVO.subMenuId}" /> <input type="hidden"
														name="merchantUid" value="${SESSION_MERCHANT_UID}" /> <input
														type="hidden" name="packageUid"
														value="${SESSION_PACKAGE_UID}" />
												</form>
											</div>
										</div>
									</div>
								</div>
								<!-- SEARCH_FORM end -->
							</c:when>
							<c:when test="${detailMenuVO.priority==2}">
								<!-- SEARCH_NOTE start -->
								<div id="searchNote" style="display: none";>
									<div class="container-fluid px-1">
										<div class="grid-card bg-primary bg-opacity-10 px-1 py-1">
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
								<!-- SEARCH_NOTE end -->
							</c:when>

							<c:when test="${detailMenuVO.priority==3}">
								<!-- LIST start -->
								<div id="content-container"
									class="container-fluid px-1">
									<div class="grid-card1">
										<div class="row">
											<c:if test="${not empty detailMenuVO.componentVOs}">
												<div class="col-12">
													<div class="btn-right ">
														<c:forEach items="${detailMenuVO.componentVOs}"
															var="componentVOImgBtn">
															<c:choose>
																<c:when
																	test="${componentVOImgBtn.compType=='imagebutton'}">
																${compUtil.getImageButtonComponent(componentVOImgBtn, pageContext.request.request)}
															</c:when>
															</c:choose>
														</c:forEach>
													</div>
												</div>
												<div class="col-12">
													<c:choose>
														<c:when test="${not empty SESSION_ANIMAL_LIST}">
															<div class="table-responsive">
																<table class="table table-striped table-bordered table-sm align-middle">
																	<thead>
																		<tr>
																			<c:forEach items="${detailMenuVO.componentVOs}" var="componentVO">
																				<c:if test="${componentVO.compType=='list'}">
																					<th scope="col"><c:out value="${componentVO.compName}" /></th>
																				</c:if>
																			</c:forEach>
																		</tr>
																	</thead>
																	<tbody>
																		<c:forEach items="${SESSION_ANIMAL_LIST}" var="entry">
																			<tr>
																				<c:forEach items="${detailMenuVO.componentVOs}" var="componentVO">
																					<c:if test="${componentVO.compType=='list'}">
																						<c:choose>
																							<c:when test="${componentVO.compId=='threeDots'}">
																								<td class="text-end">${compUtil.getThreeDotComponent(componentVO, pageContext.request.request, entry['action'])}</td>
																							</c:when>
																							<c:otherwise>
																								<td><c:out value="${entry[componentVO.compId]}" /></td>
																							</c:otherwise>
																						</c:choose>
																					</c:if>
																				</c:forEach>
																			</tr>
																		</c:forEach>
																	</tbody>
																</table>
															</div>
														</c:when>
														<c:otherwise>
															<p class="text-muted text-center py-4">No animals found. Use Add New to register the first animal.</p>
														</c:otherwise>
													</c:choose>
												</div>
											</c:if>
										</div>
									</div>
								</div>
								<!-- LIST end -->
							</c:when>
						</c:choose>
					</c:forEach>
					<!-- SUMMARY end -->
				</c:if>
			</c:forEach>

		</c:if>
	</div>
	<%@ include file="../jsp/side-menu.jsp"%>

	<%@ include file="../jsp/footer.jsp"%>
</body>
</html>