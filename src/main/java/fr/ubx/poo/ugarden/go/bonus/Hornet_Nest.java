package fr.ubx.poo.ugarden.go.bonus;

import fr.ubx.poo.ugarden.engine.Timer;
import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.decor.Decor;

public class Hornet_Nest extends Bonus {

    private Timer spawnTimer;

    public Hornet_Nest(Position position, Decor decor) {

        super(position, decor);
        this.spawnTimer=new Timer(10);
    }
}
