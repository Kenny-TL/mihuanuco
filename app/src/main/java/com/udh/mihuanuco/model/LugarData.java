package com.udh.mihuanuco.model;

import java.util.ArrayList;

public class LugarData {

    public static ArrayList<Lugar> obtenerLugares() {

        ArrayList<Lugar> lista = new ArrayList<>();

        lista.add(new Lugar(
                "Kotosh",
                "Cultural",
                "Huánuco",
                "Complejo arqueológico conocido por el Templo de las Manos Cruzadas."
        ));

        lista.add(new Lugar(
                "Plaza de Armas de Huánuco",
                "Cultural",
                "Centro de Huánuco",
                "Espacio público representativo de la ciudad de Huánuco."
        ));

        lista.add(new Lugar(
                "Cueva de las Lechuzas",
                "Natural",
                "Tingo María",
                "Atractivo natural ubicado en el Parque Nacional Tingo María."
        ));

        lista.add(new Lugar(
                "Bella Durmiente",
                "Natural",
                "Tingo María",
                "Formación montañosa reconocida por su silueta característica."
        ));

        lista.add(new Lugar(
                "Tomayquichua",
                "Cultural",
                "Ambo, Huánuco",
                "Localidad tradicional conocida por su historia y atractivos culturales."
        ));

        return lista;
    }
}