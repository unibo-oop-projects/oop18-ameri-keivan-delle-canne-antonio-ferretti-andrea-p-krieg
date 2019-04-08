package model.managers;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import model.player.Player;
import model.player.skilltree.SkillTree;
import model.player.skilltree.SkillTreeAttribute;
import model.player.skilltree.SkillTreeImpl;

/**
 * .
 *
 */
public class SkillTreeMenagerImpl implements SkillTreeManager {

    private final Map<Player, SkillTree> skilltrees;

    /**
     * Constructor.
     * 
     * @param players is a list of all players in the actual match.
     */
    public SkillTreeMenagerImpl(final List<Player> players) {
        //TODO: this.skilltrees = players.stream().collect(Collectors.toMap(p -> p, new SkillTreeImpl()));
        this.skilltrees = new HashMap<>();
        players.forEach(p -> {
            skilltrees.put(p, new SkillTreeImpl());
        });
    }

    private void verifyPlayer(final Player player) {
        if (!skilltrees.containsKey(player)) {
            throw new IllegalStateException();
        }
    }

    private static <X> List<X> defend(final List<X> list) {
        return new LinkedList<X>(list);
    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getAllPlayerAttributes(final Player player) {
        verifyPlayer(player);
        return defend(skilltrees.get(player).getAllAttributes());

    }

    /** {@inheritDoc} **/
    @Override
    public List<SkillTreeAttribute> getUpgradeblePlayerAttributes(final Player player) {
        verifyPlayer(player);
        return defend(skilltrees.get(player).getUpgradebleAttributes());
    }

    /** {@inheritDoc} **/
    @Override
    public void upgradePlayerAttribute(final Player player, final SkillTreeAttribute attribute) {
        skilltrees.get(player).upgradeAttribute(attribute);
    }

}
