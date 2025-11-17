package com.unipe.catalogo.servlet;

import com.unipe.catalogo.dao.ItemMidiaDAO;
import com.unipe.catalogo.model.ItemMidia;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/buscar")
public class BuscarItemServlet extends HttpServlet {
    
    private ItemMidiaDAO dao = new ItemMidiaDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String termo = request.getParameter("termo");
            
            if (termo == null || termo.trim().isEmpty()) {
                request.setAttribute("itens", dao.listarTodos());
                request.setAttribute("mensagem", "Nenhum termo de busca informado. Exibindo todos os itens.");
            } else {
                List<ItemMidia> itens = dao.buscarPorTituloOuAutor(termo.trim());
                request.setAttribute("itens", itens);
                request.setAttribute("termo", termo.trim());
                
                if (itens.isEmpty()) {
                    request.setAttribute("mensagem", "Nenhum item encontrado para: " + termo);
                }
            }
            
            request.getRequestDispatcher("/resultadoBusca.jsp").forward(request, response);
            
        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao buscar itens: " + e.getMessage());
            request.getRequestDispatcher("/resultadoBusca.jsp").forward(request, response);
        }
    }
}

