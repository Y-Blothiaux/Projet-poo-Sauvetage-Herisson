package fr.ubx.poo.ugarden.game;

public record Position (int level, int x, int y) {
    @Override
    public int x() {
        return x;
    }

    @Override
    public int y() {
        return y;
    }
}
