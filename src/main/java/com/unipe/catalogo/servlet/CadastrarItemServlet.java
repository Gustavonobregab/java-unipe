package com.unipe.catalogo.servlet;

import com.unipe.catalogo.dao.ItemMidiaDAO;
import com.unipe.catalogo.model.ItemMidia;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/cadastrar")
public class CadastrarItemServlet extends HttpServlet {
    
    private ItemMidiaDAO dao = new ItemMidiaDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/cadastroItem.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String titulo = request.getParameter("titulo");
            String autorDiretor = request.getParameter("autorDiretor");
            String anoStr = request.getParameter("anoLancamento");
            String genero = request.getParameter("genero");
            String sinopse = request.getParameter("sinopse");
            String tipoMidia = request.getParameter("tipoMidia");
            
            if (titulo == null || titulo.trim().isEmpty() ||
                autorDiretor == null || autorDiretor.trim().isEmpty() ||
                anoStr == null || anoStr.trim().isEmpty() ||
                genero == null || genero.trim().isEmpty() ||
                tipoMidia == null || tipoMidia.trim().isEmpty()) {
                
                request.setAttribute("erro", "Todos os campos obrigatórios devem ser preenchidos.");
                request.getRequestDispatcher("/cadastroItem.jsp").forward(request, response);
                return;
            }
            
            int anoLancamento;
            try {
                anoLancamento = Integer.parseInt(anoStr);
                if (anoLancamento < 1000 || anoLancamento > 9999) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                request.setAttribute("erro", "Ano de lançamento deve ser um número válido entre 1000 e 9999.");
                request.getRequestDispatcher("/cadastroItem.jsp").forward(request, response);
                return;
            }
            
            if (!tipoMidia.equals("Livro") && !tipoMidia.equals("Filme") && !tipoMidia.equals("Série")) {
                request.setAttribute("erro", "Tipo de mídia inválido.");
                request.getRequestDispatcher("/cadastroItem.jsp").forward(request, response);
                return;
            }
            
            ItemMidia item = new ItemMidia();
            item.setTitulo(titulo.trim());
            item.setAutorDiretor(autorDiretor.trim());
            item.setAnoLancamento(anoLancamento);
            item.setGenero(genero.trim());
            item.setSinopse(sinopse != null ? sinopse.trim() : "");
            item.setTipoMidia(tipoMidia);
            
            if (dao.inserir(item)) {
                response.sendRedirect(request.getContextPath() + "/listar");
            } else {
                request.setAttribute("erro", "Erro ao cadastrar item. Tente novamente.");
                request.getRequestDispatcher("/cadastroItem.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            request.setAttribute("erro", "Erro inesperado: " + e.getMessage());
            request.getRequestDispatcher("/cadastroItem.jsp").forward(request, response);
        }
    }
}

