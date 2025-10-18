<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map, java.util.HashMap" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Réservation Mini Foot</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f0f0f0;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            height: 100vh;
            overflow-x: hidden;
        }

        .container {
            background-color: #fff;
            padding: 20px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            border-radius: 8px;
            width: 90%;
            max-width: 800px;
            overflow-y: auto;
            max-height: 90vh;
        }

        h1 {
            text-align: center;
            color: #ff7f00;
            margin-bottom: 20px;
        }

        .time-slot {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background-color: #ff7f00;
            color: white;
            padding: 12px;
            margin-bottom: 10px;
            border-radius: 8px;
        }

        .time-slot button {
            padding: 10px 20px;
            background-color: #fff;
            color: #ff7f00;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-weight: bold;
        }

        .time-slot button:hover {
            background-color: #ffb84d;
        }

        .status {
            font-weight: bold;
            font-size: 1.1em;
        }

        .reserved {
            color: red;
        }

        .available {
            color: green;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Réservation Mini Foot</h1>
        <%
            String[] horaires = {"8:30", "9:30", "10:30", "11:30", "12:30", "13:30", "14:30", "15:30", "16:30", "17:30", "18:30", "19:30", "20:30"};
            Map<String, String> messages = (Map<String, String>) request.getAttribute("messages");
            if (messages == null) {
                messages = new HashMap<>();
            }
        %>
        <% for (String horaire : horaires) { %>
        <form method="POST" action="ReserverStademoyenServlet">
            <div class="time-slot">
                <span><%= horaire %> - <%= Integer.parseInt(horaire.split(":")[0]) + 1 %>:30</span>
                <select name="jour">
                    <option value="Lundi">Lundi</option>
                    <option value="Mardi">Mardi</option>
                    <option value="Mercredi">Mercredi</option>
                    <option value="Jeudi">Jeudi</option>
                    <option value="Vendredi">Vendredi</option>
                    <option value="Samedi">Samedi</option>
                    <option value="Dimanche">Dimanche</option>
                </select>
                <button type="submit" name="horaire" value="<%= horaire %>">Réserver</button>
                <span class="status">
                    <%= messages.getOrDefault(horaire, "") %>
                </span>
            </div>
        </form>
        <% } %>
        <p><a href="Stades.jsp">Retour à l'accueil</a></p>
    </div>
</body>
</html>
