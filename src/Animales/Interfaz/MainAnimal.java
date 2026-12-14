package Animales.Interfaz;

import Animales.Modelo.Animal;
import Animales.Modelo.Gato;
import Animales.Modelo.IAnimal;
import Animales.Modelo.Perro;

import java.util.ArrayList;
import java.util.List;

public class MainAnimal {
    public static void main(String[] args) {

        List<IAnimal> animales = new ArrayList<>();

        animales.add(new Perro("Max"));
        animales.add(new Perro("Rocky"));
        animales.add(new Gato("Luna"));
        animales.add(new Gato("Michi"));

        for (IAnimal animal : animales) {

            if (animal instanceof Animal) {
                Animal a = (Animal) animal;

                System.out.println("Tipo: " + a.tipoAnimal()
                        + " - Nombre: " + a.getNombre()
                        + " - Sonido: " + a.comunicarse());
            }
        }
    }
}
