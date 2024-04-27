package fr.ubx.poo.ugarden.game;

import fr.ubx.poo.ugarden.go.bonus.*;
import fr.ubx.poo.ugarden.go.decor.*;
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
        // Ce constructeur permet aux éléments de la game d'être initialisés proprement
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
                    case DoorNextOpened, DoorPrevOpened:
                        decors.put(position, new OpenDoor(position));
                        break;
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
        // Cette fonction permet de récupérer la largeur du level
        return this.width;
    }

    @Override
    public int height() {
        // Cette fonction permet de récupérer la hauteur du level
        return this.height;
    }

    public Decor get(Position position) {
        // Cette fonction permet de récupérer le décor de sur la position demandée
        return decors.get(position);
    }

    @Override
    public void remove(Position position) {
        // Cette fonction permet de retirer un élément de la position demandée
        decors.remove(position);
    }

    public Collection<Decor> values() {
        // Cette fonction permet de récupérer le tableau qui contient tous les décors dans la game
        return decors.values();
    }


    @Override
    public boolean inside(Position position) {
        // Cette fonction permet de savoir si une position est dans la grille du level ou non
        return position.x()<= this.width && position.y()<=this.height ;
    }

    @Override
    public void set(Position position, Decor decor) {
        // Cette fonction permet de mettre à la position demandée le décor demandé
        if (!inside(position))
            throw new IllegalArgumentException("Illegal Position");
        if (decor != null)
            decors.put(position, decor);
    }


}
