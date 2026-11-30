package cl.duoc.Llanquihue6.ui;

import cl.duoc.Llanquihue6.data.GestorServicios;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        gestor.crearServiciosdePrueba();

        System.out.println("===Rutas Gastronomicas===");
        System.out.println(gestor.getPaseo1());
        System.out.println(gestor.getPaseo2());

        System.out.println("===Paseos Lacustres===");
        System.out.println(gestor.getPaseo1());
        System.out.println(gestor.getPaseo2());

        System.out.println("===Excursiones Culturales===");
        System.out.println(gestor.getExcursion1());
        System.out.println(gestor.getExcursion2());


    }
}
