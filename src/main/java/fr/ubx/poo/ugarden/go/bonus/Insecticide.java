package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

//Classe Insecticide correspondant aux bombes insecticides
public class Insecticide extends Bonus{
    private final Timer timer;
    public Insecticide(Position position, Decor decor) {
        super(position, decor);
        this.timer=new Timer(10);
        timer.start();
    }

    public void updateTimer(long now){
        //Boucle le timer jusqu'à ce qu'il soit finis puis supprime la bombe insecticde
        timer.update(now);
        if(timer.isntRunning()){
            this.remove();
        }
    }

    @Override
    public void takenBy(Gardener gardener) {
        //Fonction utilisée pour que le jardinier puisse récupérer la bombe insecticide
        gardener.take(this, gardener);
        System.out.println("1");
        this.remove();
    }


    public void takenBy(Hornet hornet) {
        //Fonction utilisée pour que les frelons puisse "récupérer" la bombe insecticide
        hornet.take(this, hornet);
        this.remove();
    }
}