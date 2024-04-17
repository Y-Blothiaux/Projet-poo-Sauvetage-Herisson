package fr.ubx.poo.ugarden.go;

import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.decor.Flowers;
import fr.ubx.poo.ugarden.go.decor.Tree;

public interface FlyVisitor {
    default boolean canFlyOn(Decor decor) {
        return true;
    }
    default boolean canFlyOn(Tree tree) {
        return false;
    }
    default boolean canFlyOn(Flowers flowers) {
        return true;
    }

    // TODO
}
