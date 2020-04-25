package model.block;

public class BlockImpl implements Block{

    private final double BlockSize = 50;
    private int valueBlock;

    public BlockImpl() {}

    public BlockImpl(int valueBlock) { this.valueBlock = valueBlock; }

    public double getBlockSize() { return this.BlockSize; }

    public int getValueBlock() { return this.valueBlock; }

    public void setValueBlock(int valueBlock) { this.valueBlock = valueBlock; }

}
