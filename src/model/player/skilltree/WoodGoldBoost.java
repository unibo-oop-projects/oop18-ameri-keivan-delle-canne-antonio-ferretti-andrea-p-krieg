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
public class WoodGoldBoost extends SkillTreeAttributeAbstract {

    private static final String ATTRIBUTE_NAME = "Resourse boost increase: unlock ";
    private static final int INITIAL_VALUE = 0;
    private static final int COST_VALUE = 200;
    private final List<Double> boost = Arrays.asList(1.0, 1.25, 1.50, 1.75, 2.00);
    private final List<Cost> costList;

    /**
     * TODO;
     */
    public WoodGoldBoost() {
        super(INITIAL_VALUE);
        this.costList = createCostList();
    }

    private List<Cost> createCostList() {
        final List<Cost> costList = new LinkedList<>();
        boost.forEach(d -> {
            if (d != 0) {
                final Map<Resource, Integer> map = new HashMap<>();
                map.put(new Gold(), (int) Math.round((COST_VALUE + (100 * d)) * (boost.indexOf(d) / 2)));
                map.put(new Wood(), (int) Math.round((COST_VALUE + (100 * d)) * (boost.indexOf(d) / 2)));
                costList.add(new CostImpl(map));
            } else {
                costList.add(new CostImpl());
            }
        });
        return costList;
    }

    private int getPercentualValue(final Double value) {
        return (int) Math.round((value - 1) * 100);
    }

    /** {@inheritDoc} **/
    @Override
    public String getAttributeName() {
        return ATTRIBUTE_NAME + getPercentualValue(boost.get(currentValue + 1)) + "%";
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

    public double getBoost() {
        return this.boost.get(currentValue);
    }

}
