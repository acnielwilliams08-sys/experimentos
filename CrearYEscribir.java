import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class CrearYEscribir {
    public static void main(String[] args) {
        Path archivo = Paths.get("mi_archivo.txt");
        String palabraBuscada = "Segunda";

        try {
            // 1- Sobrescribir o crear si no existe
            String contenidoInicial = "Primera linea. \nSegunda linea.";
            Files.writeString(archivo, contenidoInicial);

            // 2- Aniadir mas contenido (append)
            String lineaExtra = "\nTercera linea aniadida.";
            Files.writeString(archivo, lineaExtra, StandardOpenOption.APPEND);

            System.out.println("Archivo creado con exito.");

        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        }

        try {
            // Leer todas las lineas, ideal para archivos medios o pequenios
            List<String> lineas = Files.readAllLines(archivo);

            for (int i = 0; i < lineas.size(); i++) {
                System.out.println("Linea " + (i + 1) + ": " + lineas.get(i));
            }

            // Alternativa para archivos grandes: procesar línea por línea con un Stream
            // try (var stream = Files.lines(archivo)) {
            // stream.filter(l -> l.contains("Segunda")).forEach(System.out::println);
            // }
        } catch (IOException e) {
            System.err.println("Error al leer: " + e.getMessage());
        }

        try {
            List<String> lineas = Files.readAllLines(archivo);
            for (int i = 0; i < lineas.size(); i++) {
                if (lineas.get(i).contains(palabraBuscada)) {
                    System.out.println("Encontrada en la Linea: " + (i + 1) + ": " + lineas.get(i));
                }
            }
        } catch (IOException e) {
            System.err.println("Error en la búsqueda: " + e.getMessage());
        }
    }
}
