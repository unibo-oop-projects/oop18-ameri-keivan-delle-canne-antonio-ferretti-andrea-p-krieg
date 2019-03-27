//package model.player;
//
//import java.util.Map;
//
//import model.resources.Resource;
//
///**
// * class.
// *
// */
//public abstract class SkillTreeAttributeImpl implements SkillTreeAttribute {
//
//    private int currentValue;
//    private final Player owner;
//    /**
//     * .
//     * @param owner .
//     * @param initialValue .
//     */
//    public SkillTreeAttributeImpl(final Player owner, final int initialValue) {
//        this.currentValue = initialValue;
//        this.owner = owner;
//    }
//
//    /**
//     * {@inheritDoc}
//     */
//    @Override
//    public int getValue() {
//        return this.currentValue;
//    }
//
//    /**
//     * {@inheritDoc}
//     */
//    @Override
//    public abstract void upgrade();
//
//    /**
//     * {@inheritDoc}
//     */
//    @Override
//    public abstract Map<Resource, Integer> getCost();
//
//}
