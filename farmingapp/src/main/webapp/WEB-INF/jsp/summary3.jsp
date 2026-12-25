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
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/5.3.0/css/bootstrap.min.css">
<!-- Data Table CSS -->
<link rel='stylesheet' href='https://cdn.datatables.net/1.13.5/css/dataTables.bootstrap5.min.css'>
<!-- Font Awesome CSS -->
<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.6.3/css/font-awesome.min.css'>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />
<!-- jQuery -->
<script src='https://code.jquery.com/jquery-3.7.0.js'></script>
<!-- Data Table JS -->
<script src='https://cdn.datatables.net/1.13.5/js/jquery.dataTables.min.js'></script>
<script src='https://cdn.datatables.net/responsive/2.1.0/js/dataTables.responsive.min.js'></script>
<script src='https://cdn.datatables.net/1.13.5/js/dataTables.bootstrap5.min.js'></script>


<script src="${contextPath}/js/template.js" type='text/javascript'></script>

</head>
<body>

	<%@ include file="../jsp/header.jsp"%>

	<div class="main">
	
	<c:if test="${not empty SESSION_MENU_BANNERS}">
									<div id="content-container" class="container-fluid">
										<div class="grid-card">
										<div class="row row-cols-1 row-cols-md-12 g-2">
											<div class="carousel">
												<div class="carousel-track-container">
													<div class="carousel-track">
														<c:forEach items="${SESSION_MENU_BANNERS}" var="bannerVO">
															<div class="carousel-slide">
															<%-- ${bannerVO.logo} --%>
															<img src="${contextPath}/images/common/banner-2.png">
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
												onclick='location.href="${contextPath}${tempSubMenuVO.action}"'>
												<c:out value="${tempSubMenuVO.subMenuName}" />
											</label>
											
											<div class="panel" id="search">
											<div id="advancedSearch" style="display: none";>
												<div id="content-container" class="container-fluid">

													
														<form id="myForm" class="row" action="${contextPath}${detailMenuVO.action}" method=POST>
															<c:if test="${not empty detailMenuVO.componentVOs}">
																<c:forEach items="${detailMenuVO.componentVOs}" var="componentVO">
																	${compUtil.getComponent(componentVO)}
																</c:forEach>
															</c:if>
															<input type="hidden" name="menuUid" value="${menuUid}" />
															<input type="hidden" name="subMenuId" value="${tempSubMenuVO.subMenuId}" />
															<input type="hidden" name="merchantUid" value="${SESSION_MERCHANT_UID}" />
															<input type="hidden" name="packageUid" value="${SESSION_PACKAGE_UID}" />
														</form>
													</div>

												</div>
											</div>
										</c:if>
									</c:forEach>
								</c:when>
								<c:when test="${tempSubMenuVO.priority==2}">
								<nav class="navbar fixed-bottom navbar-expand-lg">
								<div class="tab-right">
								
									<c:set var="contextPath" value="${pageContext.request}" />
										${compUtil.getRightPanelComponent(tempSubMenuVO, contextPath)}
										
								</div>
								</nav>
								</c:when>
								<c:otherwise>
								</c:otherwise>
							</c:choose>
						</c:forEach>
					</div>

					<c:forEach items="${subMenuVO.detailMenuVOs}" var="detailMenuVO">
						<c:choose>
							<c:when test="${detailMenuVO.priority==2}">
							<div id="searchNote" style="display: none";>
								<div class="tabs" id="note" >
									<input class="input" name="tabs2" type="radio" id="tab-2"
										checked="checked" /> <label class="label1" for="tab-2">Note</label>
									<div class="panel1">
										<c:if test="${not empty detailMenuVO.componentVOs}">
										<div class="container">
												<div class="row">
											<c:forEach items="${detailMenuVO.componentVOs}" var="componentVO">
												<c:choose>
													<c:when test="${componentVO.compType=='note'}">
													<div class="col-12 col-sm-6 col-md-6">
														<p>
															<i class="${componentVO.logoPath}"></i>${componentVO.compName}
														</p>
														</div>
													</c:when>
													<c:otherwise>
													</c:otherwise>
												</c:choose>
											</c:forEach>
											</div>
											</div>
										</c:if>
									</div>
								</div>
								</div>
							</c:when>
							<c:when test="${detailMenuVO.priority==3 }">
								<div>
									<div id="content-container" class="container-fluid">
			<div class="grid-card1">
			<div class="row row-cols-3 row-cols-md-12 g-2">
											<c:if test="${not empty detailMenuVO.componentVOs}">
											<div class="col-12" >
												<div class="btn-right ">
													<c:forEach items="${detailMenuVO.componentVOs}"
														var="componentVOImgBtn">
														<c:choose>
															<c:when test="${componentVOImgBtn.compType=='imagebutton'}">
																${compUtil.getImageButtonComponent(componentVOImgBtn, contextPath.request)}
															</c:when>
														</c:choose>
													</c:forEach>
												</div>
</div>
<div class="col-12" >
												<div id="list" style="display: block";>
													<div class="table-responsive">
														<table id="summary"
															class="table table-striped table-bordered nowrap table-sm">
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
																					<c:when test="${componentVO.compType=='list' && componentVO.actionType=='image'}">
																						<td> <div class="d-inline-block rounded-circle bg-primary text-white p-2 ms-2">
    S
  </div></td>
																					</c:when>
																					<c:when test="${componentVO.compType=='list'}">
																						<td>${entry[componentVO.compId]}</td>
																						</c:when>
																						<c:otherwise>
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
													<c:forEach items="${SESSION_ANIMAL_LIST}" var="entry">
														<div id="content-container" class="container-fluid">
			<div class="grid-card">
   <div class="row row-cols-3 row-cols-md-4 g-2">
      <img src="https://mdbcdn.b-cdn.net/img/new/slides/041.webp"/>
   
    <div class="col-md-8">
      <div class="card-body">
        <h5 class="card-title">Card title</h5>
        <p class="card-text">
          This is a wider card 
        </p>
        <p class="card-text">
          <small class="text-muted">Last updated 3 mins ago</small>
        </p>
      </div>
    </div>
     </div>
  </div>
</div>
</c:forEach>
													</c:if>

												</div>
</div>
											</c:if>
											</div>
										</div>
									</div>
								</div>
							</c:when>
							<c:when test="${detailMenuVO.priority==4}">
								<%-- <c:set var="contextPath" value="${pageContext.request.contextPath}" /> --%>
								
							</c:when>
						</c:choose>
					</c:forEach>
				</c:if>
			</c:forEach>
		</c:if>
	</div>
	<%@ include file="../jsp/side-menu.jsp"%>
	<%-- <script src="${contextPath}/js/banner.js" type='text/javascript'></script> --%>
</body>
</html>