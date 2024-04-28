package fr.ubx.poo.ugarden.go;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.go.bonus.*;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

//Interface pour la récupération de bonus
public interface TakeVisitor {

    default void take(Key key, Gardener gardener) {
        //Récupération d'un clé
        gardener.setKey(true);
        System.out.println("I'm taking the key, I should open something ...");
    }

    default void take(PoisonedApple poisonedApple, Gardener gardener) {
        //Récupération d'une pomme pourrie
        gardener.setDiseaseLevel(gardener.getDiseaseLevel()+1);
        gardener.setGardenerTimer();
        gardener.getGardenerTimer().start();
        System.out.println("I'm eating the Bad apple, I'm getting sick");

    }

    default void take(Apple apple, Gardener gardener) {
        //Récupération d'une pomme
        gardener.setDiseaseLevel(1);
        if (gardener.getEnergy() <= gardener.getGame().configuration().energyBoost()) {
            gardener.setEnergy(gardener.getGame().configuration().energyBoost());
        } else { gardener.setEnergy(100); }
        gardener.setGardenerTimer(null);
        System.out.println("I'm eating the GOOD apple, I'm feeling energized");

    }

    default void take(Hedgehog hedgehog, Gardener gardener) {
        //Récupération du hérisson
        gardener.setWon(true);
        System.out.println("I won, I saved the hedgehog !!!");

    }

    default void take(Insecticide insecticide, Gardener gardener) {
        //Récupération d'une bombe insecticide ( jardinier / gardener )
        gardener.setInsecticideNumb(gardener.getInsecticideNumb()+1);
        System.out.println("I'm taking this bottle of insecticide, I'm protected !");

    }

    default void take(Insecticide insecticide, Hornet hornet) {
        //Récupération d'une bombe insecticide (horner / frelon)
        System.out.println("An hornet committed suicide");
        hornet.remove();
    }

    default void take(Hornet hornet, Gardener gardener) {
        //Récupération d'un frelon (jardinier)
        gardener.setEnergy(gardener.getEnergy()-20);
        System.out.println("A Hornet attacked me, I'm hurt");
    }
}
