<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />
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
<!-- jQuery -->
<script src='https://code.jquery.com/jquery-3.7.0.js'></script>
<!-- Data Table JS -->
<script
	src='https://cdn.datatables.net/1.13.5/js/jquery.dataTables.min.js'></script>
<script
	src='https://cdn.datatables.net/responsive/2.1.0/js/dataTables.responsive.min.js'></script>
<script
	src='https://cdn.datatables.net/1.13.5/js/dataTables.bootstrap5.min.js'></script>
<!-- <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" /> -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />

<script src="${contextPath}/js/template.js" type='text/javascript'></script>

</head>
<body>

	<%@ include file="../jsp/header.jsp"%>

	<div class="main">
		<c:if test="${not empty subMenuVOs}">
			<c:forEach items="${subMenuVOs}" var="subMenuVO">
				<c:if test="${subMenuVO.priority==1}">
					<div class="tabs">
						<c:forEach items="${tempSubMenuVOs}" var="tempSubMenuVO">
							<c:choose>
								<c:when test="${tempSubMenuVO.priority==1}">
									<c:forEach items="${tempSubMenuVO.detailMenuVOs}"
										var="detailMenuVO">
										<c:if test="${detailMenuVO.priority==1}">
											<input class="input" name="tabs" type="radio" checked />
											<label class="label"
												style="border-radius: .25rem 0rem 0rem 0rem"
												onclick='location.href="${pageContext.request.contextPath}${tempSubMenuVO.action}"'>
												<c:out value="${tempSubMenuVO.subMenuName}" />
											</label>
											<div class="panel" id="search">
												<div id="content-container" class="container">
												
												
												<p>
  <a class="btn btn-primary" data-bs-toggle="collapse" href="#collapseExample" role="button" aria-expanded="false" aria-controls="collapseExample">
    Link with href
  </a>
  <button class="btn btn-primary" type="button" data-bs-toggle="collapse" data-bs-target="#collapseExample" aria-expanded="false" aria-controls="collapseExample">
    Button with data-bs-target
  </button>
</p>
<div class="collapse" id="collapseExample">
  <div class="card card-body">
    Some placeholder content for the collapse component. This panel is hidden by default but revealed when the user activates the relevant trigger.
  </div>
</div>
												
												
												
													<form id="myForm" class="row"
														action="${pageContext.request.contextPath}${detailMenuVO.action}"
														method=POST>
														<c:if test="${not empty detailMenuVO.componentVOs}">
															<c:forEach items="${detailMenuVO.componentVOs}"
																var="componentVO">
															${compUtil.getComponent(componentVO)}
														</c:forEach>
														</c:if>
														<input type="hidden" name="menuUid" value="${menuUid}" />
														<input type="hidden" name="subMenuId"
															value="${tempSubMenuVO.subMenuId}" /> <input
															type="hidden" name="merchantUid"
															value="${SESSION_MERCHANT_UID}" /> <input type="hidden"
															name="packageUid" value="${SESSION_PACKAGE_UID}" />
													</form>
												</div>
											</div>
										</c:if>
									</c:forEach>
								</c:when>
								<c:when test="${tempSubMenuVO.priority==2}">
									<c:set var="contextPath" value="${pageContext.request}" />
										${compUtil.getRightPanelComponent(tempSubMenuVO, contextPath)}
								</c:when>
								<c:otherwise>
								</c:otherwise>
							</c:choose>
						</c:forEach>
					</div>

					<c:forEach items="${subMenuVO.detailMenuVOs}" var="detailMenuVO">
						<c:choose>
							<c:when test="${detailMenuVO.priority==2}">
								<div class="tabs" id="note" style="display: none">
									<input class="input" name="tabs3" type="radio" id="tab-3"
										checked="checked" /> <label class="label1" for="tab-3">Note</label>
									<div class="panel1">
										<c:if test="${not empty detailMenuVO.componentVOs}">
											<c:forEach items="${detailMenuVO.componentVOs}"
												var="componentVO">
												<c:choose>
													<c:when test="${componentVO.compType=='note'}">
														<p>
															<i class="${componentVO.logoPath}"></i>${componentVO.compName}
														</p>
													</c:when>
													<c:otherwise>
													</c:otherwise>
												</c:choose>
											</c:forEach>
										</c:if>
									</div>
								</div>
							</c:when>

							<c:when
								test="${detailMenuVO.priority==3 && SESSION_ENABLE_LIST=='Y'}">
								<div>
									<div class="tabs">
										<input class="input" name="tabs4" type="radio" checked /> <label
											class="label2"
											onclick='location.href="${contextPath}${tempSubMenuVO.action}"'>
										</label>
										<div class="panel2">
											<c:if test="${not empty detailMenuVO.componentVOs}">

												<button onclick="myFunction()">Change View</button>

												<div id="list" style="display: block";>
													<div class="table-responsive">
														<table id="summary"
															class="table table-striped table-bordered table-sm">
															<thead>
																<tr
																	style="color: #fff; background-color: rgb(46, 109, 164);">
																	<c:forEach items="${detailMenuVO.componentVOs}"
																		var="componentVO">
																		<c:choose>
																			<c:when test="${componentVO.compType=='list'}">
																				<th>${componentVO.compName}</th>
																			</c:when>
																		</c:choose>
																	</c:forEach>
																</tr>
															</thead>
															<tbody>
																<c:if test="${not empty SESSION_ANIMAL_LIST}">
																	<c:forEach items="${SESSION_ANIMAL_LIST}" var="entry">
																		<tr>
																			<c:forEach items="${detailMenuVO.componentVOs}"
																				var="componentVO">
																				<%-- <c:out value="${entry.key}" /> --%>
																				<c:choose>
																					<c:when test="${componentVO.compType=='list' && componentVO.compId=='threeDots'}">
																						<%-- <c:set var="contextPath1" value="${contextPath.request}" /> --%>
																						<td>${compUtil.getThreeDotComponent(componentVO, contextPath.request ,entry['action'])}</td>
																					</c:when>
																					<c:otherwise>
																						<td>${entry[componentVO.compId]}</td>
																					</c:otherwise>
																				</c:choose>
																			</c:forEach>
																		</tr>
																	</c:forEach>
																</c:if>
															</tbody>
														</table>
													</div>
												</div>
												<div id="grid" style="display: none";>
													<c:if test="${not empty SESSION_ANIMAL_LIST}">
														<div class="container mt-6 mb-6">
															<div class="d-flex justify-content-center row">
																<div class="col-md-10">
																	<c:forEach items="${SESSION_ANIMAL_LIST}" var="entry">

																		<div class="row p-2 bg-white border rounded">
																			<div class="col-md-3 mt-1">
																							<img
																								class="img-fluid img-responsive rounded product-image"
																								src="https://i.imgur.com/QpjAiHq.jpg">
																						</div>
																					<div class="col-md-6 mt-1">
																					<c:forEach items="${detailMenuVO.componentVOs}"
																				var="componentVO">
																				<c:if
																						test="${componentVO.compType=='list' && componentVO.actionType=='text' }">
																							<div class="mt-1 mb-1 spec-1">
																								<span>${componentVO.compName} :
																									${entry[componentVO.compId]} </span>
																							</div>
																							</c:if>
																							</c:forEach>
																						</div>	
																						
																					<div class="col-md-3 mt-1">
																					<c:forEach items="${detailMenuVO.componentVOs}"
																				var="componentVO">
																				<c:if
																						test="${componentVO.compType=='list' && componentVO.actionType=='threedots' }">
																							<div class="mt-1 mb-1 spec-1"></div>
																							${compUtil.getThreeDotComponent(componentVO, contextPath1 ,entry['action'])}
																						</c:if>
																						</c:forEach>
																						</div>	
																						
																				
																			</div>

																	</c:forEach>
																</div>
															</div>
														</div>
													</c:if>

												</div>

											</c:if>
										</div>
									</div>
								</div>
							</c:when>
							<c:when test="${detailMenuVO.priority==4}">

								<c:set var="contextPath"
									value="${pageContext.request.contextPath}" />
								<c:if test="${not empty SESSION_MENU_BANNERS}">
									<div class="tabs">
										<input class="input" name="tabs5" type="radio" checked /> <label
											class="label3" onclick='location.href="#"'> </label>
										<div class="panel3">
											<div class="carousel">
												<div class="carousel-track-container">
													<div class="carousel-track">
														<c:forEach items="${SESSION_MENU_BANNERS}" var="bannerVO">
															<div class="carousel-slide">${bannerVO.logo}</div>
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
								</c:if>

							</c:when>
						</c:choose>
					</c:forEach>
				</c:if>
			</c:forEach>
		</c:if>
	</div>
	<%@ include file="../jsp/side-menu.jsp"%>
	<script src="${contextPath}/js/banner.js" type='text/javascript'></script>
</body>
</html>