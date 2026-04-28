import java.util.*;

class Process {
    int id;
    int burstTime;

    Process(int id, int burstTime) {
        this.id = id;
        this.burstTime = burstTime;
    }
}

public class Main {

    public static void main(String[] args) {

        // Create processes
        Queue<Process> processQueue = new LinkedList<>();
        processQueue.add(new Process(1, 3));
        processQueue.add(new Process(2, 4));
        processQueue.add(new Process(3, 2));
        processQueue.add(new Process(4, 3));
        processQueue.add(new Process(5, 2));

        int cores = 3;

        // Each core current process
        Process[] coreProcess = new Process[cores];
        int[] remainingTime = new int[cores];

        int time = 0;
        int completed = 0;
        int totalProcesses = processQueue.size();

        System.out.println("----- CPU Scheduling Simulation -----");

        while (completed < totalProcesses) {

            System.out.println("\nTime " + time + ":");

            for (int i = 0; i < cores; i++) {

                // If core is free, assign new process
                if (coreProcess[i] == null && !processQueue.isEmpty()) {
                    coreProcess[i] = processQueue.poll();
                    remainingTime[i] = coreProcess[i].burstTime;
                    System.out.println("Core" + (i + 1) + " → P" + coreProcess[i].id + " (Assigned)");
                }

                // If core has process
                else if (coreProcess[i] != null) {

                    remainingTime[i]--;

                    if (remainingTime[i] == 0) {
                        System.out.println("Core" + (i + 1) + " → P" + coreProcess[i].id + " (Completed)");
                        coreProcess[i] = null;
                        completed++;
                    } else {
                        System.out.println("Core" + (i + 1) + " → P" + coreProcess[i].id + " (Running)");
                    }
                }

                // If core idle
                else {
                    System.out.println("Core" + (i + 1) + " → Idle");
                }
            }

            time++;
        }

        System.out.println("\n------------------------------------");
        System.out.println("Total Time Taken: " + time);
        System.out.println("Throughput: " + totalProcesses + " processes completed");
    }
}