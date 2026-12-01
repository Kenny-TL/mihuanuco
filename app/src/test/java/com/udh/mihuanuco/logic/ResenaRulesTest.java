package com.udh.mihuanuco.logic;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ResenaRulesTest {

    @Test
    public void calificacionFueraDeRango_esInvalida() {
        assertNotNull(ResenaRules.validar(0, "Comentario válido"));
        assertNotNull(ResenaRules.validar(6, "Comentario válido"));
    }

    @Test
    public void comentarioCorto_esInvalido() {
        assertNotNull(ResenaRules.validar(4, "hola"));
    }

    @Test
    public void datosValidos_noDanError() {
        assertNull(ResenaRules.validar(5, "Muy buen lugar"));
    }
}