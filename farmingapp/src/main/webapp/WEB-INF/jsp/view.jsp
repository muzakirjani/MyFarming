<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<c:set var="menuUid" value="${SESSION_SEL_MENU_UID}" />
<c:set var="map" value="${SESSION_SUB_MENU_MAP}" />
<c:set var="subMenuVOs" value="${map[menuUid]}" />
<c:set var="tempSubMenuVOs" value="${map[menuUid]}" />

<html>
<head>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/twitter-bootstrap/5.3.0/css/bootstrap.min.css">
	
<link rel="icon" href="${contextPath}/images/common/favicon-64.png">
</head>
<body>
	<%@ include file="../jsp/header.jsp"%>
	<div class="main">
		<c:if test="${not empty subMenuVOs}">
			<c:forEach items="${subMenuVOs}" var="subMenuVO">
				<c:if test="${subMenuVO.priority==5}">
					<div class="tabs">
						<c:forEach items="${tempSubMenuVOs}" var="tempSubMenuVO">
							<c:choose>
								<c:when test="${tempSubMenuVO.priority==1}">
									<c:set var="contextPath" value="${pageContext.request}" />
										${compUtil.getLeftPanelComponent(tempSubMenuVO, contextPath)}
										<c:set var="SESSION_BACK_ACTION" value="${tempSubMenuVO.action}" scope="session"/>
							</c:when>
								<c:when test="${tempSubMenuVO.priority==5}">
									<c:forEach items="${tempSubMenuVO.detailMenuVOs}"
										var="detailMenuVO">
										<c:if test="${detailMenuVO.priority==1}">
											<input class="input" name="tabs" type="radio" checked />
											<label class="label"
												style="border-radius: 0rem .25rem 0rem 0rem"
												onclick='location.href="#"'> <c:out
													value="${tempSubMenuVO.subMenuName}" />
											</label>
											<div class="panel">
												<div id="content-container" class="container-xxl">
													<form name="view" 
														action="${pageContext.request.contextPath}${detailMenuVO.action}"
														method=POST>
														<c:if test="${not empty detailMenuVO.componentVOs}">
															<div class="table-responsive"
																style="padding-left: 0px; padding-right: 0px;">
																<table
																	class="table table-striped table-bordered table-sm">
																	<tbody>
																		<c:forEach items="${detailMenuVO.componentVOs}"
																			var="componentVO">
																		${compUtil.getViewComponent(componentVO)}	
																	</c:forEach>
																	</tbody>
																</table>
															</div>
														</c:if>
														<input type="hidden" name="menuUid" value="${menuUid}" />
														<input type="hidden" name="subMenuUid"
															value="${subMenuVO.subMenuUid}" />
													</form>
												</div>
											</div>
										</c:if>
									</c:forEach>
								</c:when>
								<c:otherwise>
								</c:otherwise>
							</c:choose>
						</c:forEach>
					</div>

				</c:if>
			</c:forEach>
		</c:if>
	</div>
	<%@ include file="../jsp/side-menu.jsp"%>
</body>
</html>