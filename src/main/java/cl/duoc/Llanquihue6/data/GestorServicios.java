package cl.duoc.Llanquihue6.data;

import cl.duoc.Llanquihue6.model.*;

public class GestorServicios {
    private RutaGastronomica ruta1, ruta2;
    private PaseoLacustre paseo1, paseo2;
    private ExcursionCultural excursion1, excursion2;

    public void crearServiciosdePrueba() {
        ruta1 = new RutaGastronomica("Cerveza 860",4,3);
        ruta2 = new RutaGastronomica("Cafeteria Pucara",2,2);

        paseo1 = new PaseoLacustre("Playa los Cisnes",4,"Barco");
        paseo2 = new PaseoLacustre("Mirador Rio Maullin",1,"Lancha");

        excursion1 = new ExcursionCultural("Iglesia de Loncotoro",2,"Templo Patrimonial");
        excursion2 = new ExcursionCultural("Museo Pablo Fierro", 2,"Casa Museo");
    }

    public RutaGastronomica getRuta1() {
        return ruta1;}
    public RutaGastronomica getRuta2() {
        return ruta2;}
    public PaseoLacustre getPaseo1() {
        return paseo1;}
    public PaseoLacustre getPaseo2() {
        return paseo2;}
    public ExcursionCultural getExcursion1() {
        return excursion1;}
    public ExcursionCultural getExcursion2() {
        return excursion2;}
}
