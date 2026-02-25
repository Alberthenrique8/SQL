package br.com.albert;

import br.com.albert.dao.generic.jdbc.dao.IProdutoDAO;
import br.com.albert.dao.generic.jdbc.dao.ProdutoDAO;
import br.com.domin.Produto;
import org.testng.annotations.Test;

import java.util.List;

import static org.junit.Assert.*;
import static org.testng.AssertJUnit.assertTrue;

public class ProdutoTest {

    private IProdutoDAO produtoDAO = new ProdutoDAO();

    @Test
    public void cadastrarTest() throws Exception {
        produtoDAO = new ProdutoDAO();

        Produto produto = new Produto();
        produto.setNome("Machado");
        produto.setCodigo("10");
        Integer countCad = produtoDAO.cadastrar(produto);
        assertTrue(countCad ==1);
        Produto produto1 = produtoDAO.buscar("10");
        assertNotNull(produto1);
        assertEquals(produto.getCodigo(), produto1.getCodigo());
        assertEquals(produto.getNome(), produto1.getNome());
         Integer countDel = produtoDAO.excluir(produto1);
         assertTrue(countDel == 1);
    }

   @Test
   public void buscarTest() throws Exception {
        produtoDAO = new ProdutoDAO();
        Produto produto = new Produto();
       produto.setNome("Machado");
       produto.setCodigo("10");
       Integer countCad = produtoDAO.cadastrar(produto);
       assertTrue(countCad == 1);
       Produto produto1 = produtoDAO.buscar(produto.getCodigo());
       assertNotNull(produto1);
       assertEquals(produto.getNome(), produto1.getNome());
       assertEquals(produto.getCodigo(), produto1.getCodigo());
       Integer countDel = produtoDAO.excluir(produto1);
       assertTrue(countDel == 1);
   }

   @Test
    public void excluirTest() throws Exception {
        produtoDAO = new  ProdutoDAO();

        Produto produto = new Produto();
        produto.setNome("Machado");
        produto.setCodigo("10");
        Integer countCad = produtoDAO.cadastrar(produto);
        assertTrue(countCad == 1);

        Produto produto1 = produtoDAO.buscar("10");
        assertNotNull(produto1);
        assertEquals(produto.getCodigo(), produto1.getCodigo());
       assertEquals(produto.getNome(), produto1.getNome());
       Integer countDel = produtoDAO.excluir(produto1);
       assertTrue(countDel == 1);
   }

   @Test
    public void buscarTodosTest() throws Exception {
        produtoDAO = new ProdutoDAO();

        Produto produto = new Produto();
        produto.setNome("Machado");
       produto.setCodigo("10");
       Integer countCad = produtoDAO.cadastrar(produto);
       assertTrue(countCad == 1);

       Produto produto2 = new Produto();
       produto2.setNome("Picareta");
       produto2.setCodigo("20");
       Integer countCad2 = produtoDAO.cadastrar(produto2);
       assertTrue(countCad2 == 1);

       List<Produto> list = produtoDAO.buscarTodos();
       assertNotNull(list);
       assertEquals(2, list.size());

       int countDel = 0;
       for (Produto pro : list) {
           produtoDAO.excluir(pro);
           countDel++;
       }
       assertEquals(list.size(), countDel);
       list = produtoDAO.buscarTodos();
       assertEquals(list.size(), 0);
   }

   @Test
    public void atualizarTest() throws Exception {
        produtoDAO = new ProdutoDAO();

        Produto produto = new Produto();
        produto.setNome("Machado");
       produto.setCodigo("10");
       Integer countCad = produtoDAO.cadastrar(produto);
       assertTrue(countCad == 1);

       Produto produto1 = produtoDAO.buscar("10");
       assertNotNull(produto1);
       assertEquals(produto.getCodigo() , produto1.getCodigo());
       assertEquals(produto.getNome() , produto1.getNome());

       produto1.setNome("Picareta");
       produto1.setCodigo("20");
       Integer countUpdate = produtoDAO.atualizar(produto1);
       assertTrue(countUpdate == 1);

       Produto produto2 = produtoDAO.buscar("10");
       assertNull(produto2);

       Produto produto3 = produtoDAO.buscar("20");
       assertNotNull(produto3);
       assertEquals(produto1.getId(), produto3.getId());
       assertEquals(produto1.getCodigo(), produto3.getCodigo());
       assertEquals(produto1.getNome(), produto3.getNome());

       List<Produto> list = produtoDAO.buscarTodos();
       for (Produto pro : list) {
           produtoDAO.excluir(pro);
       }

   }

}
