# CarnetRecettes

A recipe book web application built with Java Servlets and JSP (Jakarta EE). The interface is in French.

## Features

- **Add a recipe**: name, ingredients and steps
- **List all recipes** and open a recipe's detail page
- **Search** recipes by name (case-insensitive)
- **Delete** a recipe

Recipes are kept in memory, so they are lost when the server restarts.

## Tech stack

- Java 17, Jakarta Servlet 6 / JSP 3.1
- Maven (WAR packaging), also importable as an Eclipse Dynamic Web Project
- Apache Tomcat 10.1+

## Run locally

```bash
mvn package
cp target/CarnetRecettes.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

Then open http://localhost:8080/CarnetRecettes/liste.

In Eclipse: **Import → Existing Projects into Workspace**, then **Run on Server** with Tomcat 10.1.

## Routes

| Route | Method | Description |
|---|---|---|
| `/liste` | GET | All recipes |
| `/ajouter` | GET / POST | Add form / create a recipe |
| `/detail?id=` | GET | Recipe details |
| `/rechercher?nom=` | GET | Search by name |
| `/supprimer?id=` | GET | Delete a recipe |

## Project structure

```
src/main/java/model/Recette.java          recipe model
src/main/java/dao/RecetteRepository.java  in-memory storage
src/main/java/servlet/                    one servlet per route
src/main/webapp/jsp/                      views
```
