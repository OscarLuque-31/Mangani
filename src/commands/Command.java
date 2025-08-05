package commands; // Es una buena idea ponerlos en su propio paquete

import java.util.List;

public interface Command {
    /**
     * Ejecuta la lógica del comando.
     * @param args La lista de argumentos específicos para este comando 
     * (sin incluir el nombre del comando en sí).
     */
    void execute(List<String> args);
}