<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Choisissez un Stade</title>
    <style>
        body {
            display: flex;
            justify-content: center; 
            align-items: center;
            height: 100vh; 
            margin: 0;
            background-color: #f4f4f4; 
            font-family: Arial, sans-serif; 
        }

        
        .container {
            display: flex;
            justify-content: space-between; 
            width: 80%; 
            max-width: 1200px; 
        }

        
        .stadium {
            display: flex;
            justify-content: center; 
            align-items: center;
            width: 30%; 
            height: 300px;
            background-color: #ff7f00; 
            color: white;
            font-size: 2em; 
            border-radius: 8px; 
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2); 
            text-align: center;
            cursor: pointer;
            transition: transform 0.3s ease-in-out; 
            text-decoration: none; 
        }

        .stadium:hover {
            transform: scale(1.05); 
        }

        @media (max-width: 768px) {
            .stadium {
                font-size: 1.5em;
                width: 45%; 
            }
        }

        .container > .stadium:not(:last-child) {
            margin-right: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <a href="grandStade.jsp" class="stadium">
            Grand Stade
        </a>

        <a href="stademoyen.jsp" class="stadium">
            Stade Moyen
        </a>

        <a href="MiniFoot.jsp" class="stadium">
            Mini Foot
        </a>
        <a href="NewFile.jsp" class="stadium">
            acceuil
        </a>
    </div>
    
</body>
</html>
