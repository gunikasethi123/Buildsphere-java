public class Project {

    private int projectId;
    private String projectName;
    private String description;
    private String status;
    private String priority;
    private int progress;

  
    public Project(int projectId, String projectName, String description,
                   String status, String priority, int progress) {

        this.projectId = projectId;
        this.projectName = projectName;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.progress = progress;
    }

   
    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public int getProgress() {
        return progress;
    }

 
    public void updateStatus(String status) {
        this.status = status;
    }

 
    public void updateProgress(int progress) {
        this.progress = progress;
    }

    public void displayProject() {

        System.out.println("\n----- PROJECT -----");

        System.out.println("Project ID   : " + projectId);
        System.out.println("Project Name : " + projectName);
        System.out.println("Description  : " + description);
        System.out.println("Status       : " + status);
        System.out.println("Priority     : " + priority);
        System.out.println("Progress     : " + progress + "%");
    }
}