//Written by Robert Albetel
public class ProcessScheduler {
    private LLQueue<Process> processes;
    private Process currentProcess;
    public ProcessScheduler() {
        processes = new LLQueue<>();
        currentProcess = null;
    }
    public void addProcess(Process p) {
        if (p != null) {
            processes.enqueue(p);
        }
    }
    public Process getCurrentProcess() {
        return currentProcess;
    }
    public void runNextProcess() {
        currentProcess = processes.dequeue();
    }
    public void cancelCurrentProcess() {
        currentProcess = null;
    }
    public void printProcessQueue() {
        processes.print();
    }
}