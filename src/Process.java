public class Process {
    private String name;
    private double completionTime;
    public Process() {
        name = "none";
        completionTime = 0.0;
    }
    public Process(String name, double completionTime) {
        this.name = name;
        this.completionTime = completionTime;
    }
    public String getName() {
        return name;
    }
    public double getCompletionTime() {
        return completionTime;
    }
    public void setName(String name) {
        if (name != null)
            this.name = name;
    }
    public void setCompletionTime(double completionTime) {
        if (completionTime >= 0.0)
            this.completionTime = completionTime;
    }
    @Override
    public String toString() {
        return "Process Name: " + name + ", Completion Time: " + completionTime;
    }
}