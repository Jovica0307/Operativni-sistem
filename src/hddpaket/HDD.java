package hddpaket;
import java.util.ArrayList;

public class HDD {

    private static int SIZE=1000;
    private ArrayList<Block> blockList;

    public HDD(){

        blockList=new ArrayList<>(SIZE);
        for(int i=0;i<SIZE;i++)
            blockList.add(new Block(i));

    }

    public ArrayList<Block> getBlockList() {
        return blockList;
    }
}
