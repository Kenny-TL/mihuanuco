package com.udh.mihuanuco.logic;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PropuestaRulesTest {

    private static final String DESCRIPCION_OK = "Descripción suficientemente larga para pasar";

    @Test
    public void nombreMuyCorto_esInvalido() {
        assertNotNull(PropuestaRules.validar("ab", DESCRIPCION_OK));
    }

    @Test
    public void descripcionCorta_esInvalida() {
        assertNotNull(PropuestaRules.validar("Laguna Lauricocha", "muy corta"));
    }

    @Test
    public void datosValidos_noDanError() {
        assertNull(PropuestaRules.validar("Laguna Lauricocha", DESCRIPCION_OK));
    }

    @Test
    public void soloPendienteSePuedeModificar() {
        assertTrue(PropuestaRules.puedeModificar("Pendiente"));
        assertFalse(PropuestaRules.puedeModificar("Aprobada"));
        assertFalse(PropuestaRules.puedeModificar("Rechazada"));
    }
}