package model.bonusblock;

public interface Strategy<B extends BonusBlock> {

    void hitted(B bonusBlock);

}

