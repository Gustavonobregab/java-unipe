package com.unipe.catalogo.dao;

import com.unipe.catalogo.model.ItemMidia;
import com.unipe.catalogo.util.FabricaDeConexoes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemMidiaDAO {
    
    public boolean inserir(ItemMidia item) {
        String sql = "INSERT INTO item_midia (titulo, autor_diretor, ano_lancamento, genero, sinopse, tipo_midia) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = FabricaDeConexoes.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, item.getTitulo());
            stmt.setString(2, item.getAutorDiretor());
            stmt.setInt(3, item.getAnoLancamento());
            stmt.setString(4, item.getGenero());
            stmt.setString(5, item.getSinopse());
            stmt.setString(6, item.getTipoMidia());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            if (linhasAfetadas > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    item.setId(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir item: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    public boolean atualizar(ItemMidia item) {
        String sql = "UPDATE item_midia SET titulo=?, autor_diretor=?, ano_lancamento=?, genero=?, sinopse=?, tipo_midia=? WHERE id=?";
        
        try (Connection conn = FabricaDeConexoes.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, item.getTitulo());
            stmt.setString(2, item.getAutorDiretor());
            stmt.setInt(3, item.getAnoLancamento());
            stmt.setString(4, item.getGenero());
            stmt.setString(5, item.getSinopse());
            stmt.setString(6, item.getTipoMidia());
            stmt.setInt(7, item.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar item: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    public boolean excluir(Integer id) {
        String sql = "DELETE FROM item_midia WHERE id=?";
        
        try (Connection conn = FabricaDeConexoes.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir item: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    public ItemMidia buscarPorId(Integer id) {
        String sql = "SELECT * FROM item_midia WHERE id=?";
        ItemMidia item = null;
        
        try (Connection conn = FabricaDeConexoes.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                item = mapearResultSet(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar item por ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return item;
    }
    
    public List<ItemMidia> listarTodos() {
        String sql = "SELECT * FROM item_midia ORDER BY titulo";
        List<ItemMidia> itens = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexoes.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                itens.add(mapearResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar itens: " + e.getMessage());
            e.printStackTrace();
        }
        
        return itens;
    }
    
    public List<ItemMidia> buscarPorTituloOuAutor(String termo) {
        String sql = "SELECT * FROM item_midia WHERE titulo LIKE ? OR autor_diretor LIKE ? ORDER BY titulo";
        List<ItemMidia> itens = new ArrayList<>();
        
        try (Connection conn = FabricaDeConexoes.obterConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String termoBusca = "%" + termo + "%";
            stmt.setString(1, termoBusca);
            stmt.setString(2, termoBusca);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                itens.add(mapearResultSet(rs));
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar itens: " + e.getMessage());
            e.printStackTrace();
        }
        
        return itens;
    }
    
    private ItemMidia mapearResultSet(ResultSet rs) throws SQLException {
        ItemMidia item = new ItemMidia();
        item.setId(rs.getInt("id"));
        item.setTitulo(rs.getString("titulo"));
        item.setAutorDiretor(rs.getString("autor_diretor"));
        item.setAnoLancamento(rs.getInt("ano_lancamento"));
        item.setGenero(rs.getString("genero"));
        item.setSinopse(rs.getString("sinopse"));
        item.setTipoMidia(rs.getString("tipo_midia"));
        return item;
    }
}

