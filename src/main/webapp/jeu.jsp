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
    <title>Jeu du nombre mystérieux</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <main class="card">
        <h1>Jeu du nombre mystérieux</h1>
        <p class="subtitle">Devinez le nombre entier compris entre <strong>1</strong> et <strong>100</strong>.</p>

        <c:if test="${not empty erreur}">
            <div class="alert alert-error">
                <c:out value="${erreur}" />
            </div>
        </c:if>

        <c:if test="${empty erreur and not empty jeuBean.message}">
            <div class="alert alert-hint">
                <c:out value="${jeuBean.message}" />
            </div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/jeu" class="game-form">
            <div class="form-row">
                <label for="nombre">Renseignez un nombre :</label>
                <input type="number"
                       id="nombre"
                       name="nombre"
                       min="1"
                       max="100"
                       value="<c:out value='${jeuBean.nombreSaisi}' />"
                       required
                       autofocus>
            </div>

            <p class="counter">
                Nombre de tentatives effectuées :
                <strong><c:out value="${jeuBean.nbTentatives}" /> / <c:out value="${jeuBean.maxTentatives}" /></strong>
            </p>

            <div class="actions">
                <button type="submit" class="btn btn-primary">Envoyer</button>
            </div>
        </form>
    </main>
</body>
</html>
