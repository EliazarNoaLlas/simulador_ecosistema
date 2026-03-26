package domain.repository;

import domain.models.Animal;
import domain.models.Ecosistema;

import java.util.List;

public interface EcosistemaRepository {
    void agregarAnimal(Ecosistema ecosistema, Animal animal);
    void eliminarAnimal(Ecosistema ecosistema, Animal animal);
    List<Animal> obtenerAnimales(Ecosistema ecosistema);
}