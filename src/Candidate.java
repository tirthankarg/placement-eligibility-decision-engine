public class Candidate {
    private String name;
    private double percentage;
    private int backlogs;
    private int graduationYear;

    // create constructor and store value
    public Candidate(String name,double percentage,int backlogs,int graduationYear){
        this.name =name;
        this.percentage=percentage;
        this.backlogs =backlogs;
        this.graduationYear=graduationYear;
    }

    // getter methods for get values.
    public String getName(){
        return name;
    }
    public int getBacklogs(){
        return backlogs;
    }
    public int getGraduationYear(){
        return graduationYear;
    }
    public double  getPercentage(){
        return percentage;
    }
}
