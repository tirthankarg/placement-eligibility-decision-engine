
public class Job {

    private String company;
    private String role;
    private double minimumPercentage;
    private int maximumBacklogs;
    private int requiredGraduationYear;
    private String[] requiedSkills;

    // create constructor and store value
    public Job(
            String company,
            String role,
            double minimumPercentage,
            int maximumBacklogs,
            int requiredGraduationYear,
            String[] requiedSkills
    ) {
        this.company = company;
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maximumBacklogs = maximumBacklogs;
        this.requiredGraduationYear = requiredGraduationYear;
        this.requiedSkills = requiedSkills;
    }

    // getter methods for get values.
    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public double getMinimumPercentage() {
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }

    // return skill array 
    public String[] getRequiredSkills() {
        return requiedSkills;
    }
}
