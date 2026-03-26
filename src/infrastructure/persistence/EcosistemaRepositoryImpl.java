package infrastructure.persistence;

import domain.exceptions.AnimalNoEncontradoException;
import domain.models.Animal;
import domain.models.Ecosistema;
import domain.repository.EcosistemaRepository;

import java.util.List;

public class EcosistemaRepositoryImpl implements EcosistemaRepository {

    @Override
    public void agregarAnimal(Ecosistema ecosistema, Animal animal) {
        ecosistema.agregarAnimal(animal);
    }

    @Override
    public void eliminarAnimal(Ecosistema ecosistema, Animal animal) {
        if (!ecosistema.getAnimales().remove(animal)) {
            throw new AnimalNoEncontradoException("Animal no encontrado en el ecosistema");
        }
    }

    @Override
    public List<Animal> obtenerAnimales(Ecosistema ecosistema) {
        return ecosistema.getAnimales();
    }
}
