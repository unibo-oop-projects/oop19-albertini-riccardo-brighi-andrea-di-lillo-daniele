package model.bonusblock;

@FunctionalInterface
public interface Strategy<B extends BonusBlock> {

    void doHit(B bonusBlock);

}

