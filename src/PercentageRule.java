
public class PercentageRule extends EligibilityRule {
    // override the method and return name of obj use for
    @Override 
    public String getRuleName(){
        return "Percentage";
    }
    
    // override the method and return boolean value after comparing values
    @Override 
    public boolean check(Candidate candidate,Job job){
        return candidate.getPercentage() >= job.getMinimumPercentage();
    }
}