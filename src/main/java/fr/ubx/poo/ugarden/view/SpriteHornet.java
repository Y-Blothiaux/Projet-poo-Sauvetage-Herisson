package fr.ubx.poo.ugarden.view;

import fr.ubx.poo.ugarden.game.Direction;
import fr.ubx.poo.ugarden.go.personage.Hornet;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class SpriteHornet extends Sprite {

    private final ColorAdjust effect = new ColorAdjust();

    public SpriteHornet(Pane layer, Hornet hornet) {
        super(layer, null, hornet);
        // effect.setBrightness(0.5);
        updateImage();
    }

    @Override
    public void updateImage() {
        // Cette fonction permet de recupere le bon sprite en fonction de l'orientation
        Hornet hornet = (Hornet) getGameObject();
        Image image = getImage(hornet.getDirection());
        setImage(image);
    }

    public Image getImage(Direction direction) {
        // Cette fonction permet de récupére le bon sprite en fonction de l'orientation
        return ImageResourceFactory.getInstance().getHornet(direction);
    }
}

