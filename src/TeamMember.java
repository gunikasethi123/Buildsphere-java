public class TeamMember {

    private int memberId;
    private String name;
    private String email;
    private String role;

    public TeamMember(int memberId, String name, String email, String role) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.role = role;
    }
    
    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public void displayMember() {

        System.out.println("\n----- TEAM MEMBER -----");

        System.out.println("Member ID : " + memberId);
        System.out.println("Name      : " + name);
        System.out.println("Email     : " + email);
        System.out.println("Role      : " + role);
    }
}