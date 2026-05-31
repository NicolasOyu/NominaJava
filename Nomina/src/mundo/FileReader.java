package mundo;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

public class FileReader {

    public FileReader() {}

    public ArrayList<Persona> readPersonas(String path) {
        ArrayList<Persona> personas = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(path)) {
            Properties props = new Properties();
            props.load(fis);

            int i = 1;
            while (true) {
                String prefix = "persona" + i;

                String nombre = props.getProperty(prefix + ".nombre");
                String apellido = props.getProperty(prefix + ".apellido");
                String email = props.getProperty(prefix + ".email");
                String telefono = props.getProperty(prefix + ".telefono");
                String sueldo = props.getProperty(prefix + ".sueldo");

                if (nombre == null && apellido == null && email == null && telefono == null) {
                    break;
                }

                Persona p = new Persona(nombre, apellido, email, telefono, sueldo);
                personas.add(p);

                i++;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return personas;
    }
}