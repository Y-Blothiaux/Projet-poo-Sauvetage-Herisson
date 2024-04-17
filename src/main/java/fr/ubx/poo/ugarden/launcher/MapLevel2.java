package fr.ubx.poo.ugarden.launcher;


import static fr.ubx.poo.ugarden.launcher.MapEntity.*;

public class MapLevel2 extends MapLevel {
    private final static int width = 13;
    private final static int height = 12;
    private final MapEntity[][] level2 = {
            {Grass, Tree, Tree, Grass, PoisonedApple, Land, Land, Land, Grass, Tree, DoorNextOpened, Grass, Nest},
            {Land, Tree, Tree, Grass, Tree, Tree, Tree, Tree, Grass, Tree, Apple, Grass, Grass,},
            {Land, Tree, Tree, Grass, Tree, Tree, Tree, Carrots, Carrots, Grass, Grass, Grass, Grass},
            {Land, Tree, Tree, Grass, Tree, Tree, Tree, Carrots, Carrots, Carrots, Carrots, Carrots, Carrots,},
            {Grass, Grass, Grass, Grass, Grass, Grass, Tree, Grass, Grass, Grass, Tree, Tree, Grass},
            {Grass, Grass, Grass, Grass, Grass, Grass, Tree, Tree, Tree, Tree, Tree, Tree, Land},
            {Grass, Grass, Grass, Grass, Grass, Grass, Flowers, Flowers, Grass, Grass, Grass, Grass, Grass},
            {Grass, Grass, Grass, Gardener, Grass, Grass, Flowers, Flowers, Grass, Grass, Grass, Grass, Grass},
            {Grass, Grass, Grass, Grass, Grass, Grass, Flowers, Flowers, Key, Grass, Grass, Grass, Grass},
            {Grass, Tree, Grass, Land, Land, Grass, Grass, Land, Land, Land, Land, Grass, Grass},
            {Tree, Tree, Grass, Land, Land, Grass, Grass, Tree, Carrots, Carrots, Grass, Grass, Grass},
            {Grass, Grass, Grass, Land, Land, Grass, Grass, Tree, Grass, Carrots, Grass, Grass, Grass}
    };

    public MapLevel2() {
        super(width, height);
        for (int i = 0; i < width; i++)
            for (int j = 0; j < height; j++)
                set(i, j, level2[j][i]);
    }
}
