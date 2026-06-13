package com.universidad.notas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicioNotasTest {

    private ServicioNotas servicio;

    @BeforeEach
    void setUp() {
        servicio = new ServicioNotas();
    }

    @Test
    void testCalcularPromedioCorrectamente() {
        // pc1=15, pc2=14, parcial=12, final=16
        // 15*0.20 + 14*0.20 + 12*0.25 + 16*0.35 = 3.0 + 2.8 + 3.0 + 5.6 = 14.4
        double resultado = servicio.calcularPromedio(15, 14, 12, 16);
        assertEquals(14.4, resultado, 0.001);
    }

    @Test
    void testValidarEstudianteAprobado() {
        double promedio = servicio.calcularPromedio(15, 14, 12, 16); // 14.4
        String estado = servicio.obtenerEstado(promedio);
        assertEquals("Aprobado", estado);
    }

    @Test
    void testValidarEstudianteDesaprobado() {
        // pc1=5, pc2=6, parcial=7, final=8
        // 5*0.20 + 6*0.20 + 7*0.25 + 8*0.35 = 1.0 + 1.2 + 1.75 + 2.8 = 6.75
        double promedio = servicio.calcularPromedio(5, 6, 7, 8);
        String estado = servicio.obtenerEstado(promedio);
        assertEquals("Desaprobado", estado);
    }

    @Test
    void testValidarRequiereRecuperacion() {
        // pc1=10, pc2=10, parcial=12, final=11
        // 10*0.20 + 10*0.20 + 12*0.25 + 11*0.35 = 2.0 + 2.0 + 3.0 + 3.85 = 10.85
        double promedio = servicio.calcularPromedio(10, 10, 12, 11);
        assertTrue(servicio.requiereRecuperacion(promedio));
    }

    @Test
    void testValidarNoRequiereRecuperacion() {
        // promedio < 10 → no requiere recuperacion
        double promedio = servicio.calcularPromedio(5, 5, 5, 5); // 5.0
        assertFalse(servicio.requiereRecuperacion(promedio));
    }
}
