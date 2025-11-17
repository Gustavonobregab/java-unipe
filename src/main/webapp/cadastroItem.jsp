<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastrar Item - Catálogo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>➕ Cadastrar Novo Item</h1>
        </header>
        
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">🏠 Início</a>
            <a href="${pageContext.request.contextPath}/listar" class="btn btn-primary">📋 Listar Itens</a>
        </nav>
        
        <main class="content">
            <c:if test="${not empty erro}">
                <div class="alert alert-error">⚠️ ${erro}</div>
            </c:if>
            
            <form action="${pageContext.request.contextPath}/cadastrar" method="post" class="form">
                <div class="form-group">
                    <label for="titulo">📖 Título *</label>
                    <input type="text" id="titulo" name="titulo" required maxlength="255" 
                           placeholder="Digite o título do livro, filme ou série">
                </div>
                
                <div class="form-group">
                    <label for="autorDiretor">👤 Autor/Diretor *</label>
                    <input type="text" id="autorDiretor" name="autorDiretor" required maxlength="255" 
                           placeholder="Digite o nome do autor ou diretor">
                </div>
                
                <div class="form-group">
                    <label for="anoLancamento">📅 Ano de Lançamento *</label>
                    <input type="number" id="anoLancamento" name="anoLancamento" required 
                           min="1000" max="9999" placeholder="Ex: 2020">
                </div>
                
                <div class="form-group">
                    <label for="genero">🎭 Gênero *</label>
                    <input type="text" id="genero" name="genero" required maxlength="100" 
                           placeholder="Ex: Drama, Ação, Comédia, Ficção Científica">
                </div>
                
                <div class="form-group">
                    <label for="tipoMidia">📚 Tipo de Mídia *</label>
                    <select id="tipoMidia" name="tipoMidia" required>
                        <option value="">Selecione o tipo...</option>
                        <option value="Livro">📚 Livro</option>
                        <option value="Filme">🎬 Filme</option>
                        <option value="Série">📺 Série</option>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="sinopse">📝 Sinopse</label>
                    <textarea id="sinopse" name="sinopse" rows="5" 
                              placeholder="Digite uma breve descrição do conteúdo (opcional)"></textarea>
                </div>
                
                <div class="form-actions">
                    <button type="submit" class="btn btn-success">✅ Cadastrar</button>
                    <a href="${pageContext.request.contextPath}/listar" class="btn btn-secondary">❌ Cancelar</a>
                </div>
            </form>
        </main>
    </div>
</body>
</html>

