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

class CPUScheduler
{
    private PriorityQueue<Process> queue = new PriorityQueue<>();

    public void addProcess(Process p)
    {
        queue.add(p);
        System.out.println("Process P" + p.processId + " added.");
    }

    public void executeProcesses()
    {
        System.out.println("\nCPU Execution Started");

        while(!queue.isEmpty())
        {
            Process p = queue.poll();

            System.out.println("\nExecuting Process: P" + p.processId);

            try
            {
                Thread.sleep(p.burstTime * 1000L);
            }
            catch(InterruptedException e)
            {
                Thread.currentThread().interrupt();
                System.out.println("Process interrupted.");
                return;
            }

            System.out.println("Process P" + p.processId + " completed.");
        }

        System.out.println("\nAll Processes Completed!");
    }
}

public class ProcessScheduler
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        CPUScheduler scheduler = new CPUScheduler();

        System.out.print("Enter number of processes: ");

        int n = sc.nextInt();

        for(int i = 1; i <= n; i++)
        {
            System.out.print("Enter Burst Time for P" + i + ": ");
            int burst = sc.nextInt();

            System.out.print("Enter Priority for P" + i + ": ");
            int priority = sc.nextInt();

            scheduler.addProcess(new Process(i, burst, priority));
        }

        scheduler.executeProcesses();

        sc.close();
    }
}

