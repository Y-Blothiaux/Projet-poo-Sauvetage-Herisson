/*
 * Copyright (c) 2020. Laurent Réveillère
 */

package fr.ubx.poo.ugarden.view;

import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class SpriteGardener extends Sprite {

    private final ColorAdjust effect = new ColorAdjust();

    public SpriteGardener(Pane layer, Gardener gardener) {
        super(layer, null, gardener);
        // effect.setBrightness(0.5);
        updateImage();
    }

    @Override
    public void updateImage() {
        // Cette fonction permet d'ajuster le sprite du frelon en fonction  de son orientation
        Gardener gardener = (Gardener) getGameObject();
        Image image = getImage(gardener.getDirection());
        setImage(image);
    }

    public Image getImage(Direction direction) {
        // Cette fonction permet de récupére le bon sprite en fonction de l'orientation
        return ImageResourceFactory.getInstance().getGardener(direction);
    }
}
