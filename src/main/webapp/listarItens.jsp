<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Listar Itens - Catálogo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Lista de Itens</h1>
        </header>
        
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">🏠 Início</a>
            <a href="${pageContext.request.contextPath}/cadastrar" class="btn btn-success">➕ Novo Item</a>
            <a href="${pageContext.request.contextPath}/buscar" class="btn btn-info">🔍 Buscar</a>
        </nav>
        
        <main class="content">
            <c:if test="${not empty erro}">
                <div class="alert alert-error">⚠️ ${erro}</div>
            </c:if>
            
            <c:choose>
                <c:when test="${empty itens}">
                    <div class="empty-state">
                        <p style="font-size: 1.2em; margin-bottom: 20px;">📭 Nenhum item cadastrado ainda.</p>
                        <a href="${pageContext.request.contextPath}/cadastrar" class="btn btn-success">➕ Cadastrar Primeiro Item</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div style="margin-bottom: 20px; color: var(--text-light);">
                        <strong>Total de itens: ${itens.size()}</strong>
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

