package com.unipe.catalogo.servlet;

import com.unipe.catalogo.dao.ItemMidiaDAO;
import com.unipe.catalogo.model.ItemMidia;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/detalhes")
public class DetalhesItemServlet extends HttpServlet {
    
    private ItemMidiaDAO dao = new ItemMidiaDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String idStr = request.getParameter("id");
            
            if (idStr == null || idStr.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/listar");
                return;
            }
            
            int id = Integer.parseInt(idStr);
            ItemMidia item = dao.buscarPorId(id);
            
            if (item == null) {
                response.sendRedirect(request.getContextPath() + "/listar");
                return;
            }
            
            request.setAttribute("item", item);
            request.getRequestDispatcher("/detalhesItem.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/listar");
        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao carregar detalhes: " + e.getMessage());
            request.getRequestDispatcher("/detalhesItem.jsp").forward(request, response);
        }
    }
}

