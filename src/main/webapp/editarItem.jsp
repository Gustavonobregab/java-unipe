<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Editar Item - Catálogo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>✏️ Editar Item</h1>
        </header>
        
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">🏠 Início</a>
            <a href="${pageContext.request.contextPath}/listar" class="btn btn-primary">📋 Listar Itens</a>
        </nav>
        
        <main class="content">
            <c:if test="${not empty erro}">
                <div class="alert alert-error">⚠️ ${erro}</div>
            </c:if>
            
            <c:if test="${not empty item}">
                <form action="${pageContext.request.contextPath}/editar" method="post" class="form">
                    <input type="hidden" name="id" value="${item.id}">
                    
                    <div class="form-group">
                        <label for="titulo">📖 Título *</label>
                        <input type="text" id="titulo" name="titulo" required maxlength="255" 
                               value="${item.titulo}">
                    </div>
                    
                    <div class="form-group">
                        <label for="autorDiretor">👤 Autor/Diretor *</label>
                        <input type="text" id="autorDiretor" name="autorDiretor" required maxlength="255" 
                               value="${item.autorDiretor}">
                    </div>
                    
                    <div class="form-group">
                        <label for="anoLancamento">📅 Ano de Lançamento *</label>
                        <input type="number" id="anoLancamento" name="anoLancamento" required 
                               min="1000" max="9999" value="${item.anoLancamento}">
                    </div>
                    
                    <div class="form-group">
                        <label for="genero">🎭 Gênero *</label>
                        <input type="text" id="genero" name="genero" required maxlength="100" 
                               value="${item.genero}">
                    </div>
                    
                    <div class="form-group">
                        <label for="tipoMidia">📚 Tipo de Mídia *</label>
                        <select id="tipoMidia" name="tipoMidia" required>
                            <option value="">Selecione o tipo...</option>
                            <option value="Livro" ${item.tipoMidia == 'Livro' ? 'selected' : ''}>📚 Livro</option>
                            <option value="Filme" ${item.tipoMidia == 'Filme' ? 'selected' : ''}>🎬 Filme</option>
                            <option value="Série" ${item.tipoMidia == 'Série' ? 'selected' : ''}>📺 Série</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="sinopse">📝 Sinopse</label>
                        <textarea id="sinopse" name="sinopse" rows="5">${item.sinopse}</textarea>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn btn-success">💾 Salvar Alterações</button>
                        <a href="${pageContext.request.contextPath}/listar" class="btn btn-secondary">❌ Cancelar</a>
                    </div>
                </form>
            </c:if>
        </main>
    </div>
</body>
</html>

