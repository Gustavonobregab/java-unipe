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

@WebServlet("/listar")
public class ListarItensServlet extends HttpServlet {
    
    private ItemMidiaDAO dao = new ItemMidiaDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            List<ItemMidia> itens = dao.listarTodos();
            request.setAttribute("itens", itens);
            request.getRequestDispatcher("/listarItens.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao listar itens: " + e.getMessage());
            request.getRequestDispatcher("/listarItens.jsp").forward(request, response);
        }
    }
}

