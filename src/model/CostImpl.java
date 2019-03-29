package model;

import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import model.resources.Resource;

/**
 * classe del costo. VEDI SE L'interfaccia è necessaria.
 *
 */
public class CostImpl implements Cost {

    private static final String FREE = "Free";

    private final Optional<Map<Resource, Integer>> cost;

    /**
     * if is free.
     */
    public CostImpl() {
        this.cost = Optional.empty();
    }

    /**
     * 
     * @param cost of the action to do.
     */
    public CostImpl(final Map<Resource, Integer> cost) {
        this.cost = Optional.of(cost);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Map<Resource, Integer>> getCost() {
        return cost;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        if (!cost.isPresent()) {
            return FREE;
        } else {
            String result = "";
            boolean first = true;
            for (Entry<Resource, Integer> e : getCost().get().entrySet().stream()
                    .sorted((e1, e2) -> e1.getKey().getName().compareTo(e2.getKey().getName()))
                    .collect(Collectors.toList())) {
                if (first) {
                    result += (e.getValue() + " " + e.getKey().getName());
                    first = false;
                } else {
                    result += (", " + e.getValue() + " " + e.getKey().getName());
                }
            }
            return result;
        }
    }

}
