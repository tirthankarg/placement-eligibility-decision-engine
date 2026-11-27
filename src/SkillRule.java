
public class SkillRule extends EligibilityRule {
    // override the method and return name of obj use for

    @Override
    public String getRuleName() {
        return "SkillRule";
    }

    // override the method and return boolean value after comparing values
    @Override
    public boolean check(Candidate candidate, Job job) {
        String[] requiredSkills = job.getRequiredSkills();

        // check the skills matches or not
        for (String s : requiredSkills) {
            // call hasSkill of candidate to check one by one skills.
            if (!candidate.hasSkill(s)) {
                return false;
            }
        }

        return true;
    }
}
