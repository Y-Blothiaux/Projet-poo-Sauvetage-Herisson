/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.go;

import fr.ubx.poo.ugarden.game.Game;
import fr.ubx.poo.ugarden.game.Position;

/**
 * A GameObject is an entity in the grid, it may know its position
 */
public abstract class GameObject {

    public final Game game;
    private boolean deleted = false;
    private boolean modified = true;
    private Position position;

    public GameObject(Game game, Position position) {
        this.game = game;
        this.position = position;
    }

    public GameObject(Position position) {
        this(null, position);
    }

    public Position getPosition() {
        //Fonction renvoyant la position
        return position;
    }

    public void setPosition(Position position) {
        //Fonction définissant la position
        this.position = position;
        setModified(true);
    }

    public boolean isModified() {
        //Fonction renvoyant si l'objet est modifié
        return modified;
    }

    public void setModified(boolean modified) {
        //Fonction définissant si l'objet est modifié
        this.modified = modified;
    }

    public boolean isDeleted() {
        //Fonction renvoyant si l'objet est supprimé
        return deleted;
    }

    public void update(long now) {
        //Fonction mettant à jour, override par les sous-classes personnages
    }

    public void remove() {
        //Fonction définissant l'objet comme supprimé
        deleted = true;
    }
}
