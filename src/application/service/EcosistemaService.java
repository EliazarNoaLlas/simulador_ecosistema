package application.service;

import domain.models.Animal;
import domain.models.Ecosistema;
import domain.repository.EcosistemaRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EcosistemaService {

    private final EcosistemaRepository repository;

    public EcosistemaService(EcosistemaRepository repository) {
        this.repository = repository;
    }

    public void simularDia(Ecosistema ecosistema) {
        List<Animal> copia = new ArrayList<>(repository.obtenerAnimales(ecosistema));

        for (Animal a : copia) {
            a.mover(ecosistema.getAncho(), ecosistema.getAlto());
            procesarEncuentros(a, copia);
            if (!a.estaVivo()) {
                repository.eliminarAnimal(ecosistema, a);
            }
            Animal cria = a.reproducir();
            if (cria != null) {
                repository.agregarAnimal(ecosistema, cria);
            }
        }
    }

    private void procesarEncuentros(Animal a, List<Animal> copia) {
        for (Animal b : copia) {
            if (!a.equals(b) && a.getPosX() == b.getPosX() && a.getPosY() == b.getPosY()
                    && a.getEspecie().equals("Depredador") && b.getEspecie().equals("Presa")) {
                a.comer(5);
                b.perderEnergia(10);
            }
        }
    }

    public Map<String, Integer> mostrarEstadisticas(Ecosistema ecosistema) {
        Map<String, Integer> conteo = new HashMap<>();
        for (Animal a : repository.obtenerAnimales(ecosistema)) {
            conteo.put(a.getEspecie(), conteo.getOrDefault(a.getEspecie(), 0) + 1);
        }
        return conteo;
    }
}
