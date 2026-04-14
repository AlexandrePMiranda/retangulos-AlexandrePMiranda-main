package br.ufba.poo.lista2;

import java.lang.reflect.Modifier;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import org.junit.Test;

import static br.ufba.designjudge.DesignJudge.field;
import static br.ufba.designjudge.DesignJudge.klass;
import br.ufba.designjudge.elems.ClassElement;
import br.ufba.designjudge.elems.Element;

public class RetangulosTest {

    private String pkg = getClass().getPackageName();

    @Test
    public void testClasses() {
        klass(pkg + ".Ponto").mustExist();
        klass(pkg + ".Dimensao").mustExist();
        klass(pkg + ".Retangulo").mustExist();
    }

    @Test
    public void testPontoPossuiAtributosIndicados() {
        ClassElement ponto = klass(pkg + ".Ponto");
        Element x = ponto.get(field("x"));
        Element y = ponto.get(field("y"));
        x.mustExist();
        y.mustExist();
        x.mustHaveModifier(Modifier.PRIVATE);
        y.mustHaveModifier(Modifier.PRIVATE);
    }

    @Test
    public void testDimensaoPossuiAtributosIndicados() {
        ClassElement ponto = klass(pkg + ".Dimensao");
        Element altura = ponto.get(field("altura"));
        Element largura = ponto.get(field("largura"));
        largura.mustExist();
        altura.mustExist();
        largura.mustHaveModifier(Modifier.PRIVATE);
        altura.mustHaveModifier(Modifier.PRIVATE);
    }

    @Test
    public void testRetanguloPossuiAtributosIndicados() {
        ClassElement ponto = klass(pkg + ".Retangulo");
        Element x = ponto.get(field("x"));
        Element y = ponto.get(field("y"));
        Element altura = ponto.get(field("altura"));
        Element largura = ponto.get(field("largura"));
        x.mustExist();
        y.mustExist();
        largura.mustExist();
        altura.mustExist();
        x.mustHaveModifier(Modifier.PRIVATE);
        y.mustHaveModifier(Modifier.PRIVATE);
        largura.mustHaveModifier(Modifier.PRIVATE);
        altura.mustHaveModifier(Modifier.PRIVATE);
    }

    @Test
    public void testPontoToString() {
        Ponto p = new Ponto(5, 4);
        String result = p.toString();
        assertEquals("(5.0,4.0)", result);
    }

    @Test
    public void testDimensaoToString() {
        Dimensao d = new Dimensao(3, 4);
        String result = d.toString();
        assertEquals("l:3.0 - a:4.0", result);
    }

    @Test
    public void testRetanguloToString() {
        Ponto p = new Ponto(5, 4);
        Dimensao d = new Dimensao(3, 4);
        Retangulo r = new Retangulo(p, d);
        assertEquals("(5.0,4.0) l:3.0 - a:4.0", r.toString());
    }

    @Test
    public void testGetOrigem() {
        Ponto p = new Ponto(10, 5);
        Dimensao d = new Dimensao(5, 6);
        Retangulo r = new Retangulo(p, d);
        Ponto p2 = r.getOrigem();
        if (!(p.getX() == p2.getX() && p.getY() == p2.getY()))
            fail();
    }

    @Test
    public void testGetAreaGetPerimetro() {
        Ponto p = new Ponto(4, 5);
        Dimensao d = new Dimensao(5, 2);
        Retangulo r = new Retangulo(p, d);
        double area = r.getArea();
        double perimetro = r.getPerimetro();
        assertEquals(area, 5 * 2, 0.001);
        assertEquals(perimetro, 7 * 2, 0.001);
    }

    @Test
    public void testEqualsEquivalente() {
        Ponto p1 = new Ponto(4, 5);
        Dimensao d1 = new Dimensao(5, 2);
        Retangulo r1 = new Retangulo(p1, d1);
        Retangulo r2 = new Retangulo(4, 5, 5, 2);
        Ponto p3 = new Ponto(3, 2);
        Dimensao d3 = new Dimensao(2, 5);
        Retangulo r3 = new Retangulo(p3, d3);
        assertTrue(r1.equals(r2));
        assertTrue(r1.equivalente(r3));
    }

    @Test
    public void testRetanguloDimensao() {
        Retangulo r = new Retangulo(1, 2, 3, 4);
        assertEquals(new Dimensao(3, 4), r.getDimensao());
        assertNotEquals(new Dimensao(4, 3), r.getDimensao());
        assertNotEquals(new Dimensao(3, 3), r.getDimensao());
        assertNotEquals(new Dimensao(4, 4), r.getDimensao());
    }

    @Test
    public void testRetanguloOrigem() {
        Retangulo r = new Retangulo(5, 6, 7, 8);
        assertEquals(new Ponto(5, 6), r.getOrigem());
        assertNotEquals(new Ponto(6, 5), r.getOrigem());
        assertNotEquals(new Ponto(5, 5), r.getOrigem());
        assertNotEquals(new Ponto(6, 6), r.getOrigem());
    }

    @Test
    public void testRetanguloGetters() {
        Retangulo r = new Retangulo(new Ponto(3, 4), new Dimensao(5, 6));
        assertEquals(3, r.getX(), 0.001);
        assertEquals(4, r.getY(), 0.001);
        assertEquals(5, r.getLargura(), 0.001);
        assertEquals(6, r.getAltura(), 0.001);
    }

    @Test
    public void testNotEquivalente() {
        Ponto p1 = new Ponto(4, 5);
        Dimensao d1 = new Dimensao(5, 2);
        Retangulo r1 = new Retangulo(p1, d1);
        Dimensao d3 = new Dimensao(5, 1);
        Retangulo r3 = new Retangulo(p1, d3);
        assertFalse(r3.equivalente(r1));
    }
}

