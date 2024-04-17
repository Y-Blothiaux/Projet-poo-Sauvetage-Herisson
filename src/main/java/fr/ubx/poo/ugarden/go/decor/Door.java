package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

public class Door extends Decor{
    private boolean IsOpen = false ;
    public Door(Position position) {
        super(position);
    }



    @Override
    public boolean walkableBy(Gardener gardener) {
        return gardener.canWalkOn(this);
    }
    @Override
    public boolean flyableby(Hornet hornet) {
        return hornet.canFlyOn(this);
    }

}
