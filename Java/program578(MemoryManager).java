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

class MemoryManager
{
    private ArrayList<MemoryBlock> memory = new ArrayList<>();

    MemoryManager(int totalMemory, int blockSize)
    {
        int id = 1;

        for(int i = 0; i < totalMemory; i += blockSize)
        {
            int size = Math.min(blockSize, totalMemory - i);

            memory.add(new MemoryBlock(id++, size));
        }
    }

    // First Fit Allocation
    public void allocate(String process, int requiredMemory)
    {
        for(MemoryBlock block : memory)
        {
            if(!block.allocated && block.size >= requiredMemory)
            {
                block.allocated = true;
                block.processName = process;

                System.out.println(
                    process + " allocated " +
                    requiredMemory + " KB in Block " +
                    block.blockId
                );
                return;
            }
        }
        System.out.println("Memory allocation failed for " + process);
    }

    public void release(String process)
    {
         for(MemoryBlock block : memory)
        {
            if(block.allocated &&
               block.processName.equals(process))
            {
                block.allocated = false;
                block.processName = null;

                System.out.println(
                    "Memory released for " + process
                );

                return;
            }
        }
        System.out.println("Process not found!");
    }

    // Display Memory
    public void displayMemory()
    {
        System.out.println("\n===== MEMORY STATUS =====");

        for(MemoryBlock block : memory)
        {
            System.out.println(block);
        }
    }
