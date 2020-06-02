package model.block;

import controller.gameController.GameControllerImpl;
import controller.viewgameController.ViewGameControllerImpl;

public class BlockImpl implements Block{

    private double blockSize;
    private int valueBlock;

    public BlockImpl(int valueBlock, double strokeWidth) {
        this.valueBlock = valueBlock;
        this.blockSize = (new ViewGameControllerImpl().getBlockPaneWidth() / new GameControllerImpl().getMaxBlockOnLine())-strokeWidth;
    }

    public double getBlockSize() { return this.blockSize; }

    public void setBlockSize(int blockSize) { this.blockSize = blockSize; }

    public int getValueBlock() { return this.valueBlock; }

    public void setValueBlock(int valueBlock) { this.valueBlock = valueBlock; }

}
