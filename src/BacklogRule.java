// create sub class of EligibilityRule.
public class BacklogRule extends EligibilityRule {
    // override the method and return name of obj use for
    @Override 
    public String getRuleName(){
        return "Backlogs";
    }
    
    // override the method and return boolean value after comparing values
    @Override 
    public boolean check(Candidate candidate,Job job){
        return candidate.getBacklogs() <= job.getMaximumBacklogs();
    }
}