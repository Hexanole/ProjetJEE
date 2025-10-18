<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Succès</title>
</head>
<body>
    <h1><%= request.getAttribute("successMessage") %></h1>
    <a href="Stades.jsp">Retour à l'accueil</a>
</body>
</html>
