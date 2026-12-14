import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("          BUILDSHERE");
            System.out.println("   Student Project Workspace");
            System.out.println("================================");

            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    signup();
                    break;

                case 3:
                    System.out.println("Thank you for using BuildSphere!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    public static void login() {

        System.out.println("\n----- LOGIN -----");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String name = null;

        String sql = "SELECT name FROM users WHERE email = ? AND password = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    name = rs.getString("name");
                }
            }

        } catch (SQLException e) {

            System.out.println("Login failed!");
            System.out.println(e.getMessage());
            return;
        }

        if (name != null) {

            System.out.println("\nLogin successful!");
            System.out.println("Welcome, " + name + "!");

            dashboard(name);

        } else {

            System.out.println("\nInvalid email or password!");
        }
    }


    public static void signup() {

        System.out.println("\n----- SIGN UP -----");

        int id = readInt("Enter User ID: ");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Role: ");
        String role = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String sql = "INSERT INTO users "
                + "(user_id, name, email, role, password) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, role);
            ps.setString(5, password);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nAccount created successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to create account!");
            System.out.println(e.getMessage());
        }
    }


    public static void dashboard(String name) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("       BUILDSHERE DASHBOARD");
            System.out.println("================================");

            System.out.println("Welcome, " + name + "!");

            System.out.println("\n----- DASHBOARD -----");
            System.out.println("1. Show Dashboard Statistics");

            System.out.println("\n----- PROJECT MANAGEMENT -----");
            System.out.println("2. Add Project");
            System.out.println("3. View Projects");
            System.out.println("4. Update Project");
            System.out.println("5. Delete Project");
            System.out.println("6. Search Project");

            System.out.println("\n----- TASK MANAGEMENT -----");
            System.out.println("7. Add Task");
            System.out.println("8. View Tasks");
            System.out.println("9. Update Task");
            System.out.println("10. Delete Task");
            System.out.println("11. Search Task");

            System.out.println("\n----- TEAM MANAGEMENT -----");
            System.out.println("12. Add Team Member");
            System.out.println("13. View Team Members");

            System.out.println("\n14. Logout");

            int choice = readInt("\nEnter your choice: ");

            switch (choice) {

                case 1:
                    showDashboard();
                    break;

                case 2:
                    addProject();
                    break;

                case 3:
                    viewProjects();
                    break;

                case 4:
                    updateProject();
                    break;

                case 5:
                    deleteProject();
                    break;

                case 6:
                    searchProject();
                    break;

                case 7:
                    addTask();
                    break;

                case 8:
                    viewTasks();
                    break;

                case 9:
                    updateTask();
                    break;

                case 10:
                    deleteTask();
                    break;

                case 11:
                    searchTask();
                    break;

                case 12:
                    addTeamMember();
                    break;

                case 13:
                    viewTeam();
                    break;

                case 14:
                    System.out.println("\nLogged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    public static void showDashboard() {

        System.out.println("\n========== DASHBOARD ==========");

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM projects) AS project_count, "
                + "(SELECT COUNT(*) FROM tasks) AS task_count, "
                + "(SELECT COUNT(*) FROM team_members) AS team_count";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("\nTotal Projects : "
                        + rs.getInt("project_count"));

                System.out.println("Total Tasks    : "
                        + rs.getInt("task_count"));

                System.out.println("Team Members   : "
                        + rs.getInt("team_count"));
            }

        } catch (SQLException e) {

            System.out.println("Unable to load dashboard!");
            System.out.println(e.getMessage());
        }
    }


    public static void addProject() {

        System.out.println("\n----- ADD PROJECT -----");

        int id = readInt("Enter Project ID: ");

        System.out.print("Enter Project Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Priority: ");
        String priority = sc.nextLine();

        int progress = readInt("Enter Progress (0-100): ");

        if (progress < 0 || progress > 100) {
            System.out.println("Progress must be between 0 and 100!");
            return;
        }

        String sql = "INSERT INTO projects "
                + "(project_id, project_name, description, status, priority, progress) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, description);
            ps.setString(4, status);
            ps.setString(5, priority);
            ps.setInt(6, progress);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nProject added successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to add project!");
            System.out.println(e.getMessage());
        }
    }


    public static void viewProjects() {

        System.out.println("\n----- ALL PROJECTS -----");

        String sql = "SELECT * FROM projects";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                Project project = new Project(
                        rs.getInt("project_id"),
                        rs.getString("project_name"),
                        rs.getString("description"),
                        rs.getString("status"),
                        rs.getString("priority"),
                        rs.getInt("progress")
                );

                project.displayProject();
            }

            if (!found) {
                System.out.println("No projects found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to view projects!");
            System.out.println(e.getMessage());
        }
    }

    public static void updateProject() {

        System.out.println("\n----- UPDATE PROJECT -----");
        int id = readInt("Enter Project ID to update: ");

        System.out.print("Enter New Project Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Description: ");
        String description = sc.nextLine();

        System.out.print("Enter New Status: ");
        String status = sc.nextLine();

        System.out.print("Enter New Priority: ");
        String priority = sc.nextLine();

        int progress = readInt("Enter New Progress (0-100): ");

        if (progress < 0 || progress > 100) {
            System.out.println("Invalid progress!");
            return;
        }

        String sql = "UPDATE projects SET project_name = ?, "
                + "description = ?, status = ?, priority = ?, progress = ? "
                + "WHERE project_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setString(3, status);
            ps.setString(4, priority);
            ps.setInt(5, progress);
            ps.setInt(6, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nProject updated successfully!");
            } else {
                System.out.println("\nProject ID not found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to update project!");
            System.out.println(e.getMessage());
        }
    }


    public static void deleteProject() {

        System.out.println("\n----- DELETE PROJECT -----");

        int id = readInt("Enter Project ID to delete: ");

        System.out.print("Are you sure? (yes/no): ");
        String confirm = sc.nextLine();

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Deletion cancelled!");
            return;
        }

        String sql = "DELETE FROM projects WHERE project_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nProject deleted successfully!");
            } else {
                System.out.println("\nProject ID not found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to delete project!");
            System.out.println(e.getMessage());
        }
    }


    public static void searchProject() {

        System.out.println("\n----- SEARCH PROJECT -----");

        System.out.print("Enter Project Name to search: ");
        String name = sc.nextLine();

        String sql = "SELECT * FROM projects WHERE project_name LIKE ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    Project project = new Project(
                            rs.getInt("project_id"),
                            rs.getString("project_name"),
                            rs.getString("description"),
                            rs.getString("status"),
                            rs.getString("priority"),
                            rs.getInt("progress")
                    );

                    project.displayProject();
                }

                if (!found) {
                    System.out.println("No matching project found!");
                }
            }

        } catch (SQLException e) {

            System.out.println("Unable to search project!");
            System.out.println(e.getMessage());
        }
    }


    public static void addTask() {

        System.out.println("\n----- ADD TASK -----");

        int id = readInt("Enter Task ID: ");

        System.out.print("Enter Task Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Priority: ");
        String priority = sc.nextLine();

        System.out.print("Enter Assigned To: ");
        String assignedTo = sc.nextLine();

        String sql = "INSERT INTO tasks "
                + "(task_id, task_name, status, priority, assigned_to) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, status);
            ps.setString(4, priority);
            ps.setString(5, assignedTo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nTask added successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to add task!");
            System.out.println(e.getMessage());
        }
    }


    public static void viewTasks() {

        System.out.println("\n----- ALL TASKS -----");

        String sql = "SELECT * FROM tasks";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                Task task = new Task(
                        rs.getInt("task_id"),
                        rs.getString("task_name"),
                        rs.getString("status"),
                        rs.getString("priority"),
                        rs.getString("assigned_to")
                );

                task.displayTask();
            }

            if (!found) {
                System.out.println("No tasks found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to view tasks!");
            System.out.println(e.getMessage());
        }
    }


    public static void updateTask() {

        System.out.println("\n----- UPDATE TASK -----");

        int id = readInt("Enter Task ID to update: ");

        System.out.print("Enter New Task Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Status: ");
        String status = sc.nextLine();

        System.out.print("Enter New Priority: ");
        String priority = sc.nextLine();

        System.out.print("Enter New Assigned To: ");
        String assignedTo = sc.nextLine();

        String sql = "UPDATE tasks SET task_name = ?, status = ?, "
                + "priority = ?, assigned_to = ? WHERE task_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, status);
            ps.setString(3, priority);
            ps.setString(4, assignedTo);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nTask updated successfully!");
            } else {
                System.out.println("\nTask ID not found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to update task!");
            System.out.println(e.getMessage());
        }
    }


    public static void deleteTask() {

        System.out.println("\n----- DELETE TASK -----");

        int id = readInt("Enter Task ID to delete: ");

        System.out.print("Are you sure? (yes/no): ");
        String confirm = sc.nextLine();

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Deletion cancelled!");
            return;
        }

        String sql = "DELETE FROM tasks WHERE task_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nTask deleted successfully!");
            } else {
                System.out.println("\nTask ID not found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to delete task!");
            System.out.println(e.getMessage());
        }
    }


    public static void searchTask() {

        System.out.println("\n----- SEARCH TASK -----");

        System.out.print("Enter Task Name to search: ");
        String name = sc.nextLine();

        String sql = "SELECT * FROM tasks WHERE task_name LIKE ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {

                    found = true;

                    Task task = new Task(
                            rs.getInt("task_id"),
                            rs.getString("task_name"),
                            rs.getString("status"),
                            rs.getString("priority"),
                            rs.getString("assigned_to")
                    );

                    task.displayTask();
                }

                if (!found) {
                    System.out.println("No matching task found!");
                }
            }

        } catch (SQLException e) {

            System.out.println("Unable to search task!");
            System.out.println(e.getMessage());
        }
    }


    public static void addTeamMember() {

        System.out.println("\n----- ADD TEAM MEMBER -----");
        int id = readInt("Enter Member ID: ");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Role: ");
        String role = sc.nextLine();

        String sql = "INSERT INTO team_members "
                + "(member_id, name, email, role) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, role);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nTeam member added successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to add team member!");
            System.out.println(e.getMessage());
        }
    }

    public static void viewTeam() {

        System.out.println("\n----- TEAM MEMBERS -----");

        String sql = "SELECT * FROM team_members";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                TeamMember member = new TeamMember(
                        rs.getInt("member_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("role")
                );

                member.displayMember();
            }

            if (!found) {
                System.out.println("No team members found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to view team members!");
            System.out.println(e.getMessage());
        }
    }

    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                int value = Integer.parseInt(sc.nextLine());
                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }
}

