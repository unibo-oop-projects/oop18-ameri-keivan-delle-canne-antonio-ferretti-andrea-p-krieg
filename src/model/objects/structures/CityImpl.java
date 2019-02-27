package model.objects.structures;

import java.util.Optional;

import model.objects.Terrain;
import model.objects.unit.LowDistanceBasicUnit;
import model.objects.unit.Unit;
import model.player.Player;
import model.resources.Population;
import model.resources.Resource;

/**
 * city.
 *
 */
public class CityImpl extends AbstractResourceProducer implements City {

    private static final int POPULATION = 10;

    private Optional<Player> owner;

    /**
     * constructor.
     */
    public CityImpl() {
        super(new Population());
        this.owner = Optional.empty();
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
    public Unit createUnit() {
//DA STABILIRE
        return new LowDistanceBasicUnit(owner.get(), "PROVA");
    }

    @Override
    public int getQuantity() {
        return POPULATION;
    }

    @Override
    public Resource getResource() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean isOver() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean canBeBuilt(final Terrain terrain) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public int produce() {
        // TODO Auto-generated method stub
        return 0;
    }

}
