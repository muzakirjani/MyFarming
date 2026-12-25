<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<html>
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.5.1/jquery.min.js"
	charset="utf-8"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.min.js"></script>
<script type='text/javascript'
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script type='text/javascript' src="${contextPath}/js/banner.js"></script>

</head>

<body>
	<nav class="navbar fixed-bottom navbar-expand-lg">
		<div id="content-container" class="container-fluid">
			<div class="footer">
				<c:if test="${not empty SESSION_FOOTER_LIST}">
 							${compUtil.getFooterComponent(pageContext.request.request, SESSION_FOOTER_LIST)}
					</c:if>
			</div>
		</div>
	</nav>
	<!-- Bootstrap JS and dependencies -->

</body>
</html>