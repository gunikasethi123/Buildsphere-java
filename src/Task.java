public class Task {

    private int taskId;
    private String taskName;
    private String status;
    private String priority;
    private String assignedTo;

   
    public Task(int taskId, String taskName, String status,
                String priority, String assignedTo) {

        this.taskId = taskId;
        this.taskName = taskName;
        this.status = status;
        this.priority = priority;
        this.assignedTo = assignedTo;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

  
    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayTask() {

        System.out.println("\n----- TASK -----");

        System.out.println("Task ID      : " + taskId);
        System.out.println("Task Name    : " + taskName);
        System.out.println("Status       : " + status);
        System.out.println("Priority     : " + priority);
        System.out.println("Assigned To  : " + assignedTo);
    }
}