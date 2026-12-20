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

    public String toString()
    {
        return "Block ID: " + blockId +
               " | Size: " + size + " KB" +
               " | Status: " + (allocated ? "Allocated" : "Free") +
               " | Process: " + (processName == null ? "None" : processName);
    }
}
