import java.util.*;

class MemoryBlock
{
    int blockId;
    int size;
    boolean allocated;
    String processName;

    MemoryBlock(int id, int size)
    {
        this.blockId = id;
        this.size = size;
        this.allocated = false;
        this.processName = null;
    }
}
