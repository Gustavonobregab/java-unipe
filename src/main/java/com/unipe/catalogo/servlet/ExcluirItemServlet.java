package com.unipe.catalogo.servlet;

import com.unipe.catalogo.dao.ItemMidiaDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/excluir")
public class ExcluirItemServlet extends HttpServlet {
    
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
            dao.excluir(id);
            response.sendRedirect(request.getContextPath() + "/listar");
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/listar");
        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao excluir item: " + e.getMessage());
            request.getRequestDispatcher("/listarItens.jsp").forward(request, response);
        }
    }
}

