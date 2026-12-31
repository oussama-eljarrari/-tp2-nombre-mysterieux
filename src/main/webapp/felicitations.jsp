<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:if test="${empty jeuBean}">
    <c:redirect url="/jeu" />
</c:if>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Félicitations — Nombre mystérieux</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <main class="card card-win">
        <h1>Félicitations !</h1>
        <p class="alert alert-success">
            Vous avez trouvé le nombre mystérieux :
            <strong><c:out value="${jeuBean.nombreMysterieux}" /></strong>
        </p>

        <p class="counter">
            Nombre de tentatives effectuées :
            <strong><c:out value="${jeuBean.nbTentatives}" /> / <c:out value="${jeuBean.maxTentatives}" /></strong>
        </p>

        <div class="actions">
            <a href="${pageContext.request.contextPath}/jeu" class="btn btn-success">Rejouer</a>
        </div>
    </main>
</body>
</html>
