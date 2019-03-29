package model.player.skilltree;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import model.Cost;
import model.CostImpl;
import model.player.Player;
import model.resources.Gold;
import model.resources.Resource;
import model.resources.Wood;

/**
 * boost delle risorse.
 */
public class WoodGoldBoost implements SkillTreeAttribute {

    private static final String ATTRIBUTE_NAME = "Resourse boost increase: unlock ";
    private static final int COST_VALUE = 200;
    private final Player owner;
    private int currentValue;
    private final List<Double> boost = Arrays.asList(0.0, 0.25, 0.50, 0.75, 1.00);
    private final List<Cost> costList;

    public WoodGoldBoost(final Player owner) {
        this.owner = owner;
        this.currentValue = 0;
        this.costList = createCostList();
    }

    private List<Cost> createCostList() {
        final List<Cost> costList = new LinkedList<>();
        boost.forEach(d -> {
            if (d != 0) {
                final Map<Resource, Integer> map = new HashMap<>();
                map.put(new Gold(), (int) Math.round((COST_VALUE + (100 * d)) * (boost.indexOf(d))));
                map.put(new Wood(), (int) Math.round((COST_VALUE + (100 * d)) * (boost.indexOf(d))));
                costList.add(new CostImpl(map));
            } else {
                costList.add(new CostImpl());
            }
        });
        return costList;
    }

    /** {@inheritDoc} **/
    @Override
    public String getAttributeName() {
        return ATTRIBUTE_NAME + boost.get(currentValue + 1) * 100 + "%";
    }

    /** {@inheritDoc} **/
    @Override
    public void upgrade() {
        this.currentValue++;
    }

    /** {@inheritDoc} **/
    @Override
    public boolean canUpgrade() {
        return currentValue < boost.size() - 1;
    }

    /** {@inheritDoc} **/
    @Override
    public Cost getCost() {
        return this.costList.get(currentValue + 1);
    }

    /** {@inheritDoc} **/
    @Override
    public String getCostToString() {
        return getCost().toString();
    }

}
