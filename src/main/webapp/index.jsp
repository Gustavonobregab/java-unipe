<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Catálogo de Mídias</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Catálogo de Livros, Séries e Filmes</h1>
            <p class="subtitle">Sistema de gerenciamento de mídias</p>
        </header>
        
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/listar" class="btn btn-primary">📋 Listar Todos os Itens</a>
            <a href="${pageContext.request.contextPath}/cadastrar" class="btn btn-success">➕ Cadastrar Novo Item</a>
            <a href="${pageContext.request.contextPath}/buscar" class="btn btn-info">🔍 Buscar Itens</a>
        </nav>
        
        <main class="content">
            <div class="welcome">
                <h2>✨ Bem-vindo ao Catálogo!</h2>
                <p>Este sistema permite gerenciar um catálogo completo de livros, séries e filmes.</p>
                <p>Você pode cadastrar, listar, editar, excluir e buscar itens de mídia de forma simples e intuitiva.</p>
            </div>
            
            <div class="features">
                <div class="feature-card">
                    <h3>📚 Livros</h3>
                    <p>Cadastre e gerencie sua biblioteca pessoal</p>
                </div>
                <div class="feature-card">
                    <h3>🎬 Filmes</h3>
                    <p>Organize sua coleção de filmes favoritos</p>
                </div>
                <div class="feature-card">
                    <h3>📺 Séries</h3>
                    <p>Controle suas séries favoritas</p>
                </div>
            </div>
        </main>
        
        <footer>
            <p>&copy; 2024 Catálogo de Mídias - UNIPE</p>
        </footer>
    </div>
</body>
</html>

