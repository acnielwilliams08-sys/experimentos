import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class EliminarArchivo {
    public static void main(String[] args) {
        Path archivo = Paths.get("mi_archivo.txt");

        try {
            boolean borrado = Files.deleteIfExists(archivo);

            if (borrado) {
                System.out.println("Archivo eliminado correctamente");
            } else {
                System.out.println("El archivo no existia");
            }

        } catch (IOException e) {
            System.err.println("No se puede eliminar: " + e.getMessage());
        }
    }
}
