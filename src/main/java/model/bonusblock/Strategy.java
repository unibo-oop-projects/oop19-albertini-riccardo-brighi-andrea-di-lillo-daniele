package model.bonusblock;

/**
 * Functional interface used for the strategy pattern.
 *
 * @param <B> the bonus that use the method.
 */
@FunctionalInterface
public interface Strategy<B extends BonusBlock> {

    void doHit(B bonusBlock);

}

