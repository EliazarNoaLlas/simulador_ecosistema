package domain.models;

import java.util.Random;

public class Animal {
    private final String especie;
    private int energia;
    private int posX;
    private int posY;
    private final int maxEnergia;

    private static final Random random = new Random();

    public Animal(String especie, int energia, int posX, int posY) {
        this.especie = especie;
        this.energia = energia;
        this.maxEnergia = energia;
        this.posX = posX;
        this.posY = posY;
    }

    public String getEspecie() {
        return especie;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public void mover(int ancho, int alto) {
        posX += random.nextInt(3) - 1; // -1, 0, 1
        posY += random.nextInt(3) - 1;

        // Limitar dentro del ecosistema
        posX = Math.clamp(posX, 0, ancho - 1);
        posY = Math.clamp(posY, 0, alto - 1);
        energia--; // Mover gasta energía
    }

    public boolean estaVivo() {
        return energia > 0;
    }

    public void comer(int energiaGanada) {
        energia = Math.min(maxEnergia, energia + energiaGanada);
    }

    public Animal reproducir() {
        if (energia > maxEnergia / 2) {
            energia /= 2; // La madre pierde energía al reproducirse
            return new Animal(especie, energia, posX, posY);
        }
        return null;
    }

    public void perderEnergia(int cantidad) {
        energia -= cantidad;
    }

    @Override
    public String toString() {
        return especie + " [Energía=" + energia + ", Pos=(" + posX + "," + posY + ")]";
    }
}