package fr.ubx.poo.ugarden.go;

import fr.ubx.poo.ugarden.go.decor.*;

import java.util.concurrent.Flow;

public interface WalkVisitor {
    default boolean canWalkOn(Decor decor) {
        return true;
    }
    default boolean canWalkOn(Tree tree) {
        return false;
    }
    default boolean canWalkOn(Flowers flowers) {
        return false;
    }
    default boolean canWalkOn(Door door) {
        return false;
    }
    default boolean canWalkOn(OpenDoor door) {
        return true;
    }

    // TODO
}
