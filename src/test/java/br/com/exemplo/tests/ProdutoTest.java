package br.com.exemplo.tests;

import org.junit.jupiter.api.Test;

import br.com.exemplo.entities.Produto;

import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    @Test
    public void deveCriarProdutoAtivoPorPadrao() {
        Produto p = new Produto();
        assertTrue(p.isAtivo(), "O produto deveria ser criado como ATIVO por padrão");
    }

    @Test
    public void deveAtualizarPrecoCorretamente() {
        Produto p = new Produto();
        p.setPreco(100.0);

        assertEquals(100.0, p.getPreco());

        p.setPreco(150.50);
        assertEquals(150.50, p.getPreco());
    }

    @Test
    public void deveRespeitarIgualdadePeloId() {
        Produto p1 = new Produto(1L, "Mouse", 50.0, true);
        Produto p2 = new Produto(1L, "Mouse Editado", 90.0, false);
        Produto p3 = new Produto(2L, "Teclado", 50.0, true);

        assertEquals(p1, p2, "Produtos com mesmo ID devem ser considerados iguais (equals)");

        assertNotEquals(p1, p3);
    }
}