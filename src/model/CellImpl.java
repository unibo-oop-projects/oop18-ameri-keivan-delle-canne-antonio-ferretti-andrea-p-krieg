package model;

import java.util.Optional;

import model.objects.Pg;
import model.objects.Terrain;

//TODO if other stuff is added use builder pattern
public class CellImpl implements Cell {

    private final Terrain terrain;

    private Optional<Pg> pg;

    public CellImpl(Terrain terrain, Pg pg) {
        this.terrain = terrain;
        this.pg = Optional.of(pg);
    }

    public CellImpl(Terrain terrain) {
        this.terrain = terrain;
        this.pg = Optional.empty();
    }

    @Override
    public Terrain getTerrain() {
        return terrain;
    }

    @Override
    public Optional<Pg> getPg() {
        return pg;
    }

    @Override
    public void setPg(Pg pg) {
        if (this.pg.isPresent()) {
            throw new IllegalStateException();
        }
        this.pg = Optional.of(pg);
    }

    @Override
    public void removePg() {
        if (!this.pg.isPresent()) {
            throw new IllegalStateException();
        }
        this.pg = Optional.empty();
    }

}
