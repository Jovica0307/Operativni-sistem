package mmpaket;
import pmpaket.*;

import java.util.ArrayList;

public class RAM {

    int size;

    ArrayList<MemoryBlock> memory;

    public RAM(int size,int sizeBlock) {

        this.size=size;
        this.memory=new ArrayList<MemoryBlock>();

        for(int i=0;i<size;i+=sizeBlock){
            memory.add(new MemoryBlock(i,sizeBlock,false));
        }

    }

    public ArrayList<MemoryBlock> getMemory() {
        return memory;
    }

    public void setMemory(ArrayList<MemoryBlock> memory) {
        this.memory = memory;
    }
}
