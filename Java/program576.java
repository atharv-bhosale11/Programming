```java
import java.util.*;

class Process implements Comparable<Process>
{
    int processId;
    int burstTime;
    int priority;

    Process(int processId, int burstTime, int priority)
    {
        this.processId = processId;
        this.burstTime = burstTime;
        this.priority = priority;
    }

    @Override
    public int compareTo(Process p)
    {
        return Integer.compare(this.priority, p.priority);
    }
}

