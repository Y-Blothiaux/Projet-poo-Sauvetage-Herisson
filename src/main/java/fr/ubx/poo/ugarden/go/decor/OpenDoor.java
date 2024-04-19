package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

public class OpenDoor extends Decor{
    private boolean IsOpen = false ;
    public OpenDoor(Position position) {
        super(position);
    }

    public boolean isOpen() {
        return IsOpen;
    }

    public void setOpen(boolean open) {
        IsOpen = open;
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        return gardener.canWalkOn(this);
    }
    @Override
    public boolean flyableby(Hornet hornet) {
        return hornet.canFlyOn(this);
    }

    @Override
    public boolean OnDoor(){return true;
    }

}
