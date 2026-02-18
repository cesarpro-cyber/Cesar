
package proyectofinal;

public class CategoriaMapper {

    public static int getIdCategoria(String nombre) {
        return switch (nombre) {
            case "Bebida" -> 1;
            case "Carnico" -> 2;
            case "Aseo" -> 3;
            case "Confitura" -> 4;
            default -> 1;
        };
    }

    public static String getNombreCategoria(int id) {
        return switch (id) {
            case 1 -> "Bebida";
            case 2 -> "Carnico";
            case 3 -> "Aseo";
            case 4 -> "Confitura";
            default -> "Bebida";
        };
    }
}
