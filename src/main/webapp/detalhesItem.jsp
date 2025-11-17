<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Detalhes do Item - Catálogo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>👁️ Detalhes do Item</h1>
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
                <div class="detail-card">
                    <div class="detail-header">
                        <h2>${item.titulo}</h2>
                        <span class="badge badge-${item.tipoMidia == 'Livro' ? 'book' : item.tipoMidia == 'Filme' ? 'movie' : 'series'}">${item.tipoMidia}</span>
                    </div>
                    
                    <div class="detail-body">
                        <div class="detail-row">
                            <strong>🆔 ID:</strong>
                            <span>#${item.id}</span>
                        </div>
                        
                        <div class="detail-row">
                            <strong>👤 Autor/Diretor:</strong>
                            <span>${item.autorDiretor}</span>
                        </div>
                        
                        <div class="detail-row">
                            <strong>📅 Ano de Lançamento:</strong>
                            <span>${item.anoLancamento}</span>
                        </div>
                        
                        <div class="detail-row">
                            <strong>🎭 Gênero:</strong>
                            <span>${item.genero}</span>
                        </div>
                        
                        <c:if test="${not empty item.sinopse}">
                            <div class="detail-row full-width">
                                <strong>📝 Sinopse:</strong>
                                <p>${item.sinopse}</p>
                            </div>
                        </c:if>
                    </div>
                    
                    <div class="detail-actions">
                        <a href="${pageContext.request.contextPath}/editar?id=${item.id}" class="btn btn-warning">✏️ Editar</a>
                        <a href="${pageContext.request.contextPath}/excluir?id=${item.id}" 
                           class="btn btn-danger" 
                           onclick="return confirm('⚠️ Tem certeza que deseja excluir este item?')">🗑️ Excluir</a>
                        <a href="${pageContext.request.contextPath}/listar" class="btn btn-secondary">⬅️ Voltar</a>
                    </div>
                </div>
            </c:if>
        </main>
    </div>
</body>
</html>

