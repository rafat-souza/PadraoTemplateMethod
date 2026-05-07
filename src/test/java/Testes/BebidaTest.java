package Testes;

import PreparoBebidas.Cafe;
import PreparoBebidas.Cha;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BebidaTest {

    @Test
    public void deveRetornarCafeLongo() {
        Cafe cafe = new Cafe();
        cafe.setQuantidadeAgua(150.0f);
        cafe.setQuantidadeIngrediente(50.0f);
        assertEquals("Café Longo Preparado (pó de café e água quente)", cafe.prepararIngredientes());
    }

    @Test
    public void deveRetornarCafeExpresso() {
        Cafe cafe = new Cafe();
        cafe.setQuantidadeAgua(100.0f);
        cafe.setQuantidadeIngrediente(50.0f);
        assertEquals("Café Expresso Preparado (pó de café e água quente)", cafe.prepararIngredientes());
    }

    @Test
    public void deveRetornarInformacoesCafe() {
        Cafe cafe = new Cafe();
        cafe.setIdBebida(101);
        cafe.setNomeBebida("Café Especial da Casa");
        cafe.setQuantidadeAgua(150.0f);
        cafe.setQuantidadeIngrediente(50.0f);
        assertEquals("Bebida Quente{idBebida=101, nomeBebida='Café Especial da Casa', preparo=Café Longo Preparado (pó de café e água quente)}", cafe.getInfo());
    }

    @Test
    public void deveRetornarChaDiluido() {
        Cha cha = new Cha();
        cha.setQuantidadeAgua(280.0f);
        cha.setQuantidadeIngrediente(20.0f);
        assertEquals("Chá Diluído Preparado (sachê e água quente)", cha.prepararIngredientes());
    }

    @Test
    public void deveRetornarChaConcentrado() {
        Cha cha = new Cha();
        cha.setQuantidadeAgua(200.0f);
        cha.setQuantidadeIngrediente(20.0f);
        assertEquals("Chá Concentrado Preparado (sachê e água quente)", cha.prepararIngredientes());
    }

    @Test
    public void deveRetornarInformacoesCha() {
        Cha cha = new Cha();
        cha.setIdBebida(202);
        cha.setNomeBebida("Chá de Camomila");
        cha.setQuantidadeAgua(200.0f);
        cha.setQuantidadeIngrediente(20.0f);
        assertEquals("Chá Especial{idBebida=202, nomeBebida='Chá de Camomila', preparo=Chá Concentrado Preparado (sachê e água quente)}", cha.getInfo());
    }

}
