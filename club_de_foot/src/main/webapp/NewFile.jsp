<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Ajouter un Joueur</title>
    <style>
        body {
            display: flex;
            justify-content: center; 
            align-items: center; 
            height: 100vh; 
            margin: 0; 
            font-family: Arial, sans-serif; 
        }

        form {
            width: 40%; 
            border: 1px solid #ccc; 
            padding: 20px; 
            border-radius: 8px; 
            background-color: #f9f9f9; 
        }

        table {
            width: 100%; 
        }

        td {
            padding: 8px; 
        }

        button {
            width: 100%;
            padding: 10px;
            background-color: #ff7f00; 
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        button:hover {
            background-color: #45a049; 
        }

        input[type="text"], input[type="email"], input[type="password"] {
            width: 100%;
            padding: 10px;
            border-radius: 4px;
            border: 1px solid #ccc; 
            margin-top: 5px; 
        }

        #c {
            display: flex;
            justify-content: center;
            align-items: center;
            font-family: Arial, sans-serif; 
        }
    </style>
</head>

<body>
    <form action="ser" method="post">
        <table>
            <tr>
                <td>
                    <% 
                        String errorMessage = (String) session.getAttribute("errorMessage");
                        if (errorMessage != null) {
                    %>
                        <div style="color: red;"><%= errorMessage %></div>
                    <%
                            session.removeAttribute("errorMessage");
                        }
                    %>
                </td>
            </tr>
            <tr>
                <td><h1 id="c">Inscription</h1></td>
            </tr>
            <tr>
                <td><label for="nom">Nom :</label></td>
                <td><input type="text" id="nom" name="nom" required placeholder="Entrez votre nom"></td>
            </tr>
            <tr>
                <td><label for="prenom">Prénom :</label></td>
                <td><input type="text" id="prenom" name="prenom" required placeholder="Entrez votre prénom"></td>
            </tr>
            <tr>
                <td><label for="email">Email :</label></td>
                <td><input type="email" id="email" name="email" required placeholder="Entrez votre email"></td>
            </tr>
            <tr>
                <td><label for="cin">CIN :</label></td>
                <td>
                    <input type="text" 
                           id="cin" 
                           name="cin" 
                           required 
                           placeholder="Entrez votre CIN" 
                           pattern="^F\d{6}$" 
                           title="Le CIN doit commencer par la lettre F suivie de 6 chiffres.">
                </td>
            </tr>
            <tr>
                <td><label for="password">Password :</label></td>
                <td><input type="password" id="password" name="password" required placeholder="Entrez votre mot de passe"></td>
            </tr>
            <tr>
                <td colspan="2"><button type="submit">Valider</button></td>
            </tr>
            <tr>
                <td><label id="c">Vous avez déjà un compte ? <a href="connexion.jsp">Connexion</a></label></td>
            </tr>
        </table>
    </form>
</body>
</html>
