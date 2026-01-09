<%@ page import="java.util.List, model.Recette" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Recipe App</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<nav>
    <h1>Recipe App</h1>
</nav>

<div class="container">

    <!-- LEFT: ADD RECIPE -->
    <div class="left-column">
        <h3>Add Recipe</h3>

        <!-- IMPORTANT: action + method + name -->
        <form action="<%= request.getContextPath() %>/ajouter" method="post">

            <label>Name:</label>
            <input type="text" name="nom" required>

            <label>Ingredients:</label>
            <textarea name="ingredients" rows="5" required></textarea>

            <label>Method:</label>
            <textarea name="etapes" rows="5" required></textarea>

            <button type="submit">Add Recipe</button>
        </form>
    </div>

    <!-- RIGHT: RECIPES LIST -->
    <div class="right-column">
        <h3>Recipes List</h3>

        <form action="<%= request.getContextPath() %>/rechercher" method="get">
            <input type="text" name="nom" placeholder="Search...">
            <button type="submit">Search</button>
        </form>

        <ul>
        <%
            List<model.Recette> recettes =
                (List<model.Recette>) request.getAttribute("recettes");

            if (recettes != null && !recettes.isEmpty()) {
                for (model.Recette r : recettes) {
        %>
            <li>
  <b><%= r.getNom() %></b>

  <div class="ingredients">
  <strong>Ingredients:</strong>
  <p class="preview"><%= r.getIngredients() %></p>
</div>

<div class="method">
  <strong>Method:</strong>
  <p class="preview"><%= r.getEtapes() %></p>
</div>

  <a href="<%= request.getContextPath() %>/detail?id=<%= r.getId() %>"
   class="btn btn-view">View</a>

<a href="<%= request.getContextPath() %>/supprimer?id=<%= r.getId() %>"
   class="btn btn-delete">Delete</a>
</li>

        <%
                }
            } else {
        %>
            <p>You have no recipes.</p>
        <%
            }
        %>
        </ul>
    </div>

</div>
<script src="script.js"></script>
</body>
</html>
