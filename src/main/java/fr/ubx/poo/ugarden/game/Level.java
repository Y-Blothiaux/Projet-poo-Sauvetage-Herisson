package fr.ubx.poo.ugarden.game;

import fr.ubx.poo.ugarden.go.bonus.*;
import fr.ubx.poo.ugarden.go.decor.Decor;
import fr.ubx.poo.ugarden.go.decor.Door;
import fr.ubx.poo.ugarden.go.decor.Flowers;
import fr.ubx.poo.ugarden.go.decor.Tree;
import fr.ubx.poo.ugarden.go.decor.ground.Carrots;
import fr.ubx.poo.ugarden.go.decor.ground.Grass;
import fr.ubx.poo.ugarden.go.decor.ground.Land;
import fr.ubx.poo.ugarden.launcher.MapEntity;
import fr.ubx.poo.ugarden.launcher.MapLevel;

import java.util.Collection;
import java.util.HashMap;

public class Level implements Map {

    private final int level;
    private final int width;

    private final int height;

    private final java.util.Map<Position, Decor> decors = new HashMap<>();

    public Level(Game game, int level, MapLevel entities) {
        this.level = level;
        this.width = entities.width();
        this.height = entities.height();

        for (int i = 0; i < width; i++)
            for (int j = 0; j < height; j++) {
                Position position = new Position(level, i, j);
                MapEntity mapEntity = entities.get(i, j);
                switch (mapEntity) {
                    case Grass:
                        decors.put(position, new Grass(position));
                        break;
                    case Tree:
                        decors.put(position, new Tree(position));
                        break;
                    case Flowers:
                        decors.put(position, new Flowers(position));
                        break;
                    case Land:
                        decors.put(position, new Land(position));
                        break;
                    case Carrots:
                        decors.put(position, new Carrots(position));
                        break;
                    case DoorNextClosed:
                        decors.put(position, new Door(position));
                        break;
                    case DoorNextOpened:{
                        Decor door = new Grass(position);
                        door.setBonus(new Open_Door(position, door));
                        decors.put(position, door);
                        break;}
                    case Hedgehog:{
                        Decor hedgehog = new Grass(position);
                        hedgehog.setBonus(new Hedgehog(position, hedgehog));
                        decors.put(position, hedgehog);
                        break;}
                    case Apple:{
                        Decor apple = new Grass(position);
                        apple.setBonus(new Apple(position, apple));
                        decors.put(position, apple);
                        break;}
                    case PoisonedApple:{
                        Decor poison = new Grass(position);
                        poison.setBonus(new PoisonedApple(position, poison));
                        decors.put(position, poison);
                        break;}
                    case Nest:{
                        Decor nest = new Grass(position);
                        nest.setBonus(new Hornet_Nest(position, nest));
                        game.setNestPos(position);
                        decors.put(position, nest);
                        break;}
                    case Key: {
                        Decor key = new Grass(position);
                        key.setBonus(new Key(position, key));
                        decors.put(position, key);
                        break;
                    }
                    default:
                        throw new RuntimeException("EntityCode " + mapEntity.name() + " not processed");
                }
            }
    }

    @Override
    public int width() {
        return this.width;
    }

    @Override
    public int height() {
        return this.height;
    }

    public Decor get(Position position) {
        return decors.get(position);
    }

    @Override
    public void remove(Position position) {
        decors.remove(position);
    }

    public Collection<Decor> values() {
        return decors.values();
    }


    @Override
    public boolean inside(Position position) {
        return true;
    }

    @Override
    public void set(Position position, Decor decor) {
        if (!inside(position))
            throw new IllegalArgumentException("Illegal Position");
        if (decor != null)
            decors.put(position, decor);
    }


}
