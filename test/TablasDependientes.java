import java.util.ArrayList;

public class TablasDependientes {

    // Definimos la clase País
    static class Pais {
        String nombre;
        ArrayList<Region> regiones;

        public Pais(String nombre) {
            this.nombre = nombre;
            regiones = new ArrayList<Region>();
        }

        public void agregarRegion(Region region) {
            regiones.add(region);
        }

        public ArrayList<Region> obtenerRegiones() {
            return regiones;
        }
    }

    // Definimos la clase Región
    static class Region {
        String nombre;
        ArrayList<Ciudad> ciudades;

        public Region(String nombre) {
            this.nombre = nombre;
            ciudades = new ArrayList<Ciudad>();
        }

        public void agregarCiudad(Ciudad ciudad) {
            ciudades.add(ciudad);
        }

        public ArrayList<Ciudad> obtenerCiudades() {
            return ciudades;
        }
    }

    // Definimos la clase Ciudad
    static class Ciudad {
        String nombre;

        public Ciudad(String nombre) {
            this.nombre = nombre;
        }
    }

    public static void main(String[] args) {

        // Creamos algunos países
        Pais mexico = new Pais("México");
        Pais canada = new Pais("Canadá");

        // Creamos algunas regiones para México
        Region norte = new Region("Norte");
        Region centro = new Region("Centro");
        Region sur = new Region("Sur");

        // Creamos algunas regiones para Canadá
        Region ontario = new Region("Ontario");
        Region quebec = new Region("Quebec");

        // Creamos algunas ciudades para la región Norte de México
        Ciudad tijuana = new Ciudad("Tijuana");
        Ciudad ensenada = new Ciudad("Ensenada");

        // Agregamos las ciudades a la región Norte
        norte.agregarCiudad(tijuana);
        norte.agregarCiudad(ensenada);

        // Agregamos las regiones a México
        mexico.agregarRegion(norte);
        mexico.agregarRegion(centro);
        mexico.agregarRegion(sur);

        // Agregamos las regiones a Canadá
        canada.agregarRegion(ontario);
        canada.agregarRegion(quebec);

        // Imprimimos la lista de ciudades de la región Norte de México
        ArrayList<Ciudad> ciudadesNorte = norte.obtenerCiudades();
        System.out.println("Ciudades en la región Norte de México:");
        for (Ciudad ciudad : ciudadesNorte) {
            System.out.println(ciudad.nombre);
        }
    }
}
