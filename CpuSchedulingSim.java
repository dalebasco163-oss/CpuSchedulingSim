package modeltypesmon;
import java.util.*;

public class CpuSchedulingSim {

// Process class
static class Process {
String id;
int burst;
int remaining;
int finishTime;

Process(String id, int burst) {
this.id = id;
this.burst = burst;
this.remaining = burst;
 }
 }

// the Original process list
static ArrayList<Process> createProcesses() {
ArrayList<Process> list = new ArrayList<>();

        list.add(new Process("P1", 7));
        list.add(new Process("P2", 4));
        list.add(new Process("P3", 1));
        list.add(new Process("P4", 5));
        list.add(new Process("P5", 3));

return list;
    }

// the FCFS Algorithm
static void FCFS() {
ArrayList<Process> list = createProcesses();

int time = 0;
int totalWaiting = 0;
int totalTurnaround = 0;

System.out.println("\n========== FCFS ==========");

System.out.print("Gantt: 0");

        for (Process p : list) {
            int waiting = time;
            time += p.burst;
            int turnaround = time;

            p.finishTime = time;

            totalWaiting += waiting;
            totalTurnaround += turnaround;

System.out.print("| " + p.id + " |" + time);
}

System.out.println();

for (Process p : list) {
System.out.println(p.id + " W=" +
(p.finishTime - p.burst) + " T=" + p.finishTime);
        }

System.out.printf("AVG Waiting=%.2f%n",totalWaiting / 5.0);

System.out.printf("AVG Turnaround=%.2f%n", totalTurnaround / 5.0);
    }

// for theSJF Algorithm
static void SJF() {
ArrayList<Process> list = createProcesses();

// Sort processes by burst time
list.sort(Comparator.comparingInt(p -> p.burst));

int time = 0;
int totalWaiting = 0;
int totalTurnaround = 0;

System.out.println("\n========== SJF ==========");

System.out.print("Order: ");

for (int i = 0; i < list.size(); i++) {
System.out.print(list.get(i).id);

if (i < list.size() - 1) {
System.out.print(", ");

}
}

System.out.print("\nGantt: 0");

for (Process p : list) {
int waiting = time;
time += p.burst;
int turnaround = time;

p.finishTime = time;

totalWaiting += waiting;
totalTurnaround += turnaround;

System.out.print("| " + p.id + " |" + time);
 }

System.out.println();

for (Process p : list) {
System.out.println(p.id + " W=" + (p.finishTime - p.burst) + " T=" + p.finishTime);
        }
System.out.printf("AVG Waiting=%.2f%n", totalWaiting / 5.0);

System.out.printf("AVG Turnaround=%.2f%n", totalTurnaround / 5.0);
    }

// the Round Robin Algorithm souces google
static void RoundRobin() {
ArrayList<Process> list = createProcesses();

Queue<Process> queue = new LinkedList<>(list);

int time = 0;

System.out.println("\n========== ROUND ROBIN (q=3) ==========");

System.out.print("Gantt: 0");

while (!queue.isEmpty()) {

Process p = queue.poll();
    int quantum = 0;

int execution = Math.min(quantum, p.remaining);

p.remaining -= execution;
time += execution;

System.out.print("|" + p.id + "|" + time);

if (p.remaining > 0) {
queue.add(p);
} else {
 p.finishTime = time;
}
}

System.out.println();

int totalWaiting = 0;
int totalTurnaround = 0;

 for (Process p : list) {

int turnaround = p.finishTime;
int waiting = turnaround - p.burst;

totalWaiting += waiting;
totalTurnaround += turnaround;

System.out.println(p.id + " W=" + waiting + " T=" + turnaround);
}

System.out.printf("AVG Waiting=%.2f%n", totalWaiting / 5.0);
System.out.printf("AVG Turnaround=%.2f%n" ,  totalTurnaround / 5.0);

System.out.println("Total CPU Time: " + time);
}

// diri ang Main Method
public static void main(String[] args) {

System.out.println("CPU SCHEDULING SIMULATOR");
System.out.println("Processes: P1=7, P2=4, P3=1, P4=5, P5=3");

FCFS();
SJF();
RoundRobin();
    }
}