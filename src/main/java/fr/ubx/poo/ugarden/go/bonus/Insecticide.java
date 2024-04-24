package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.personage.Gardener;

public class Insecticide extends Bonus{
    private final Timer timer;
    public Insecticide(Position position, Decor decor) {
        super(position, decor);
        this.timer=new Timer(10);
        timer.start();
    }

    public void updateTimer(long now){
        timer.update(now);
        if(timer.isntRunning()){
            this.remove();
        }
    }

    @Override
    public void takenBy(Gardener gardener) {
        gardener.take(this, gardener);
        this.remove();
    }
}