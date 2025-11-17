package com.unipe.catalogo.servlet;

import com.unipe.catalogo.dao.ItemMidiaDAO;
import com.unipe.catalogo.model.ItemMidia;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editar")
public class EditarItemServlet extends HttpServlet {
    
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
            request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/listar");
        } catch (Exception e) {
            request.setAttribute("erro", "Erro ao carregar item: " + e.getMessage());
            request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String idStr = request.getParameter("id");
            String titulo = request.getParameter("titulo");
            String autorDiretor = request.getParameter("autorDiretor");
            String anoStr = request.getParameter("anoLancamento");
            String genero = request.getParameter("genero");
            String sinopse = request.getParameter("sinopse");
            String tipoMidia = request.getParameter("tipoMidia");
            
            if (idStr == null || idStr.trim().isEmpty() ||
                titulo == null || titulo.trim().isEmpty() ||
                autorDiretor == null || autorDiretor.trim().isEmpty() ||
                anoStr == null || anoStr.trim().isEmpty() ||
                genero == null || genero.trim().isEmpty() ||
                tipoMidia == null || tipoMidia.trim().isEmpty()) {
                
                request.setAttribute("erro", "Todos os campos obrigatórios devem ser preenchidos.");
                if (idStr != null && !idStr.trim().isEmpty()) {
                    ItemMidia item = dao.buscarPorId(Integer.parseInt(idStr));
                    request.setAttribute("item", item);
                }
                request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
                return;
            }
            
            int id = Integer.parseInt(idStr);
            int anoLancamento;
            
            try {
                anoLancamento = Integer.parseInt(anoStr);
                if (anoLancamento < 1000 || anoLancamento > 9999) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                request.setAttribute("erro", "Ano de lançamento deve ser um número válido entre 1000 e 9999.");
                ItemMidia item = dao.buscarPorId(id);
                request.setAttribute("item", item);
                request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
                return;
            }
            
            if (!tipoMidia.equals("Livro") && !tipoMidia.equals("Filme") && !tipoMidia.equals("Série")) {
                request.setAttribute("erro", "Tipo de mídia inválido.");
                ItemMidia item = dao.buscarPorId(id);
                request.setAttribute("item", item);
                request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
                return;
            }
            
            ItemMidia item = new ItemMidia();
            item.setId(id);
            item.setTitulo(titulo.trim());
            item.setAutorDiretor(autorDiretor.trim());
            item.setAnoLancamento(anoLancamento);
            item.setGenero(genero.trim());
            item.setSinopse(sinopse != null ? sinopse.trim() : "");
            item.setTipoMidia(tipoMidia);
            
            if (dao.atualizar(item)) {
                response.sendRedirect(request.getContextPath() + "/listar");
            } else {
                request.setAttribute("erro", "Erro ao atualizar item. Tente novamente.");
                request.setAttribute("item", item);
                request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("erro", "ID inválido.");
            request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("erro", "Erro inesperado: " + e.getMessage());
            request.getRequestDispatcher("/editarItem.jsp").forward(request, response);
        }
    }
}

