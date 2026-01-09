<%@ page import="model.Recette" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Recette r = (Recette) request.getAttribute("recette");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Détail de la recette</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<nav>
    <h1>Recipe App</h1>
</nav>

<div class="container1">

  <h1><%= r.getNom() %></h1>

  <div class="ingredients">
    <strong>Ingredients:</strong>
    <p><%= r.getIngredients() %></p>
  </div>

  <div class="method">
    <strong>Method:</strong>
    <p><%= r.getEtapes() %></p>
  </div>

  <a class="btn btn-back" href="<%= request.getContextPath() %>/liste">
     Retour à la liste
  </a>

</div>


</body>
</html>
