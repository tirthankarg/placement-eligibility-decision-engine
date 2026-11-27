
public class Candidate {

    private String name;
    private double percentage;
    private int backlogs;
    private int graduationYear;
    String[] skills;

    // create constructor and store value
    public Candidate(String name, double percentage, int backlogs, int graduationYear, String[] skills) {
        this.name = name;
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationYear = graduationYear;
        this.skills = skills;
    }

    // getter methods for get values.
    public String getName() {
        return name;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public double getPercentage() {
        return percentage;
    }

    // create obj for check a skill present or not
    public boolean hasSkill(String target) {
        for (String s : skills) {
            if (s.equalsIgnoreCase(target)) {
                return true;
            }
        }

        return false;
    }
}
