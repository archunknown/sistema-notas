package com.universidad.notas;

public class Main {
    public static void main(String[] args) {
        ServicioNotas servicio = new ServicioNotas();

        double promedio = servicio.calcularPromedio(15, 14, 12, 16);
        System.out.println("Promedio: " + promedio);
        System.out.println("Estado: " + servicio.obtenerEstado(promedio));
        System.out.println("Requiere recuperación: " + servicio.requiereRecuperacion(promedio));
    }
}
