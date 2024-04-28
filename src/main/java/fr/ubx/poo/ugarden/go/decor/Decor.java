package fr.ubx.poo.ugarden.go.decor;

import fr.ubx.poo.ugarden.game.Position;
import fr.ubx.poo.ugarden.go.Flyable;
import fr.ubx.poo.ugarden.go.GameObject;
import fr.ubx.poo.ugarden.go.Takeable;
import fr.ubx.poo.ugarden.go.Walkable;
import fr.ubx.poo.ugarden.go.bonus.Bonus;
import fr.ubx.poo.ugarden.go.personage.Gardener;
import fr.ubx.poo.ugarden.go.personage.Hornet;

//Classe Decor, sous-classe de GameObject, appliquée à tout les décors
public abstract class Decor extends GameObject implements Walkable, Takeable, Flyable {

    private Bonus bonus;

    public Decor(Position position) {
        super(position);
    }

    public Decor(Position position, Bonus bonus) {
        super(position);
        this.bonus = bonus;
    }

    public boolean IamGrass(){ 
        //Fonction indiquant si le décor est "Grass" donc un bloc d'herbe
        return false; 
    }

    public Bonus getBonus() {
        //Fonction renvoyant le bonus présent sur ce décor
        return bonus;
    }

    public void setBonus(Bonus bonus) {
        //Fonction permettant de définir un bonus sur ce décor
        this.bonus = bonus;
    }

    @Override
    public boolean walkableBy(Gardener gardener) {
        //Fonction pour vérifier que l'on peut marcher sur ce décor (jardinier)
        return gardener.canWalkOn(this);
    }

    @Override
    public void update(long now) {
        //Fonction pour mettre à jour ce décor
        super.update(now);
        if (bonus != null) bonus.update(now);
    }

    public boolean flyableby(Hornet hornet) {
        //Fonction pour vérifier que l'on peut voler sur ce décor (frelon)
        return hornet.canFlyOn(this);
    }
    public boolean OnDoor(){
        //Fonction indiquant si ce décor est une porte
        return false;
    }
}