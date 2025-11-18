package controllers;

import models.Persona;

public class PersonaController {

    public void ordenar(Persona[] personas) {
        for (int i = 0; i < personas.length - 1; i++) {
            for (int j = 0; j < personas.length - 1 - i; j++) {
                if (personas[j].getEdad() > personas[j + 1].getEdad()) {
                    Persona aux = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = aux;
                }
            }
        }
    }

    public Persona buscarPorEdad(Persona[] personas, int edad) {

        int bajo = 0;
        int alto = personas.length - 1;

        while (bajo <= alto) {
            int centro = (bajo + alto) / 2;
            int valorCentro = personas[centro].getEdad();

            for (int i = bajo; i <= alto; i++) {
                System.out.print(personas[i].getEdad() + " | ");
            }
            System.out.println();

            System.out.println("bajo=" + bajo 
                + " alto=" + alto 
                + " centro=" + centro 
                + " valorCentro=" + valorCentro);

            if (valorCentro == edad) {
                System.out.println("--> ENCONTRADO");
                return personas[centro];
            } else if (valorCentro < edad) {
                System.out.println("--> DERECHA");
                bajo = centro + 1;
            } else {
                System.out.println("--> IZQUIERDA");
                alto = centro - 1;
            }
        }

        return null;
    }
}