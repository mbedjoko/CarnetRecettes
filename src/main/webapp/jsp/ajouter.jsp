<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter une recette</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<div class="container">
    <h2>➕ Ajouter une recette</h2>

    <form action="<%= request.getContextPath() %>/ajouter" method="post">
        <input type="text" name="nom" placeholder="Nom" required>

        <textarea name="ingredients" placeholder="Ingrédients" required></textarea>

        <textarea name="etapes" placeholder="Étapes" required></textarea>

        <button type="submit">Ajouter</button>
    </form>

    <br>
    <a href="<%= request.getContextPath() %>/liste">⬅ Retour</a>
</div>

</body>
</html>
