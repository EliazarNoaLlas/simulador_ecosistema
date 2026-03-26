package presentation.console;

import application.service.EcosistemaService;
import domain.models.Animal;
import domain.models.Ecosistema;
import infrastructure.persistence.EcosistemaRepositoryImpl;

import java.io.PrintStream;
import java.util.Map;

public class Main {
    private static final PrintStream out = System.out;

    public static void main(String[] args) {
        Ecosistema ecosistema = new Ecosistema(10, 10);
        EcosistemaService service = new EcosistemaService(new EcosistemaRepositoryImpl());

        service.simularDia(ecosistema);
        ecosistema.agregarAnimal(new Animal("Depredador", 20, 2, 3));
        ecosistema.agregarAnimal(new Animal("Presa", 10, 5, 5));
        ecosistema.agregarAnimal(new Animal("Presa", 10, 7, 8));

        for (int i = 1; i <= 5; i++) {
            out.println("=== Dia " + i + " ===");
            service.simularDia(ecosistema);

            for (Animal a : ecosistema.getAnimales()) {
                out.println(a);
            }

            Map<String, Integer> stats = service.mostrarEstadisticas(ecosistema);
            out.println("Estadisticas: " + stats);
            out.println();
        }
    }
}
