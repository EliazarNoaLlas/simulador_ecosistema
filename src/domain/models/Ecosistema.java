package domain.models;

import java.util.ArrayList;
import java.util.List;

public class Ecosistema {
    private final int ancho;
    private final int alto;
    private final List<Animal> animales;

    public Ecosistema(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
        this.animales = new ArrayList<>();
    }

    public void agregarAnimal(Animal animal) {
        animales.add(animal);
    }

    public List<Animal> getAnimales() {
        return animales;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }
}