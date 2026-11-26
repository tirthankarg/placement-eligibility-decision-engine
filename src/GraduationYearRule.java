
public class GraduationYearRule extends EligibilityRule {
    // override the method and return name of obj use for
    @Override 
    public String getRuleName(){
        return "GraduationYear";
    }

    // override the method and return boolean value after comparing values
    @Override 
    public boolean check(Candidate candidate,Job job){
        return candidate.getGraduationYear() <= job.getRequiredGraduationYear();
    }
}