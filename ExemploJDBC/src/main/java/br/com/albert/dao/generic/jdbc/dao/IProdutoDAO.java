package br.com.albert.dao.generic.jdbc.dao;

import br.com.domin.Produto;

import java.awt.*;

public interface IProdutoDAO {

    public Integer cadastrar(Produto produto) throws Exception;

    Integer atualizar(Produto produto) throws Exception;

    public Produto buscar (String codigo) throws Exception;


    public Integer excluir(Produto produto) throws Exception;


    java.util.List<Produto> buscarTodos() throws Exception;
}
