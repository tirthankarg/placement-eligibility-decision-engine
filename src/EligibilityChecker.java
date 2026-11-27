
public class EligibilityChecker {

    // create arr of eligibility type and store percentage , backlog ,graduation year object reference
    EligibilityRule rule[] = {new PercentageRule(), new BacklogRule(), new GraduationYearRule(),new SkillRule()};

    // create method for check eligibility for  percentage , backlog ,graduation year
    public boolean check(Candidate candidate, Job job) {

        boolean eligible = true;

        // iterate over array rule one by one
        for (EligibilityRule e : rule) {
            boolean pass = e.check(candidate, job);
            if (pass) {
                System.out.println(e.getRuleName() + " : PASS");
            } else {
                System.out.println(e.getRuleName() + " : FAIL");
                eligible = false;
            }
        }

        return eligible;
    }

}
