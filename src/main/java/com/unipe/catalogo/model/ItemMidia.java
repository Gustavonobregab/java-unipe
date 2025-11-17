package com.unipe.catalogo.model;

import java.io.Serializable;

public class ItemMidia implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private String titulo;
    private String autorDiretor;
    private Integer anoLancamento;
    private String genero;
    private String sinopse;
    private String tipoMidia;
    
    public ItemMidia() {
    }
    
    public ItemMidia(Integer id, String titulo, String autorDiretor, 
                     Integer anoLancamento, String genero, String sinopse, String tipoMidia) {
        this.id = id;
        this.titulo = titulo;
        this.autorDiretor = autorDiretor;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.sinopse = sinopse;
        this.tipoMidia = tipoMidia;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getAutorDiretor() {
        return autorDiretor;
    }
    
    public void setAutorDiretor(String autorDiretor) {
        this.autorDiretor = autorDiretor;
    }
    
    public Integer getAnoLancamento() {
        return anoLancamento;
    }
    
    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    public String getSinopse() {
        return sinopse;
    }
    
    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }
    
    public String getTipoMidia() {
        return tipoMidia;
    }
    
    public void setTipoMidia(String tipoMidia) {
        this.tipoMidia = tipoMidia;
    }
    
    @Override
    public String toString() {
        return "ItemMidia{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autorDiretor='" + autorDiretor + '\'' +
                ", anoLancamento=" + anoLancamento +
                ", genero='" + genero + '\'' +
                ", tipoMidia='" + tipoMidia + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemMidia itemMidia = (ItemMidia) o;
        return id != null && id.equals(itemMidia.id);
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}

