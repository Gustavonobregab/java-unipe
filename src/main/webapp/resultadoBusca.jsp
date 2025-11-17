<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Resultado da Busca - Catálogo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>🔍 Resultado da Busca</h1>
        </header>
        
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">🏠 Início</a>
            <a href="${pageContext.request.contextPath}/listar" class="btn btn-primary">📋 Listar Todos</a>
            <a href="${pageContext.request.contextPath}/cadastrar" class="btn btn-success">➕ Novo Item</a>
        </nav>
        
        <main class="content">
            <div class="search-box">
                <form action="${pageContext.request.contextPath}/buscar" method="get" class="search-form">
                    <input type="text" name="termo" placeholder="🔍 Buscar por título ou autor/diretor..." 
                           value="${termo}" class="search-input">
                    <button type="submit" class="btn btn-info">🔍 Buscar</button>
                </form>
            </div>
            
            <c:if test="${not empty erro}">
                <div class="alert alert-error">⚠️ ${erro}</div>
            </c:if>
            
            <c:if test="${not empty mensagem}">
                <div class="alert alert-info">ℹ️ ${mensagem}</div>
            </c:if>
            
            <c:choose>
                <c:when test="${empty itens}">
                    <div class="empty-state">
                        <p style="font-size: 1.2em;">🔍 Nenhum resultado encontrado.</p>
                        <p style="margin-top: 10px; color: var(--text-light);">Tente buscar com outros termos.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div style="margin-bottom: 20px; color: var(--text-light);">
                        <strong>Resultados encontrados: ${itens.size()}</strong>
                        <c:if test="${not empty termo}">
                            <span style="margin-left: 10px;">para "<strong>${termo}</strong>"</span>
                        </c:if>
                    </div>
                    <div class="table-container">
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Título</th>
                                    <th>Autor/Diretor</th>
                                    <th>Ano</th>
                                    <th>Gênero</th>
                                    <th>Tipo</th>
                                    <th>Ações</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="item" items="${itens}">
                                    <tr>
                                        <td><strong>#${item.id}</strong></td>
                                        <td><strong>${item.titulo}</strong></td>
                                        <td>${item.autorDiretor}</td>
                                        <td>${item.anoLancamento}</td>
                                        <td>${item.genero}</td>
                                        <td><span class="badge badge-${item.tipoMidia == 'Livro' ? 'book' : item.tipoMidia == 'Filme' ? 'movie' : 'series'}">${item.tipoMidia}</span></td>
                                        <td class="actions">
                                            <a href="${pageContext.request.contextPath}/detalhes?id=${item.id}" class="btn btn-sm btn-info" title="Ver detalhes">👁️ Ver</a>
                                            <a href="${pageContext.request.contextPath}/editar?id=${item.id}" class="btn btn-sm btn-warning" title="Editar item">✏️ Editar</a>
                                            <a href="${pageContext.request.contextPath}/excluir?id=${item.id}" 
                                               class="btn btn-sm btn-danger" 
                                               title="Excluir item"
                                               onclick="return confirm('⚠️ Tem certeza que deseja excluir este item?')">🗑️ Excluir</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </main>
    </div>
</body>
</html>

