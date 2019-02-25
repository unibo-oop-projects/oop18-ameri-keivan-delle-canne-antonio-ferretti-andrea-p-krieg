package model.objects.buildings;

import java.util.Optional;


import model.objects.unit.LowDistanceBasicUnit;
import model.objects.unit.Unit;
import model.player.Player;

/**
 * city.
 *
 */
public class CityImpl implements City {

    private static final int POPULATION = 10;

    private Optional<Player> owner;

    /**
     * constructor.
     */
    public CityImpl() {
        this.owner = Optional.empty();
    }

    @Override
    public int getResource() {
        return POPULATION;
    }

    @Override
    public Optional<Player> getOwner() {
        return this.owner;
    }

    @Override
    public void setOwner(final Player player) {
        this.owner = Optional.of(player);
    }

    @Override
    public void removeOwner() {
        this.owner = Optional.empty();
    }

    @Override
    public Unit crateUnit() {
//DA STABILIRE
        return new LowDistanceBasicUnit(owner.get(), "PROVA");
    }

}
