
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.next();
        double percentage = scanner.nextDouble();
        int backlogs = scanner.nextInt();
        int graduationYear = scanner.nextInt();

        // ask number of skill
        int n = scanner.nextInt();
        // create skill array to store
        String[] skill = new String[n];

        // store skills to skill array
        for (int i = 0; i < n; i++) {
            skill[i] = scanner.next();
        }

        // create candidate obj
        Candidate candidate = new Candidate(
                name,
                percentage,
                backlogs,
                graduationYear,
                skill
        );

        // create jobs of n number
        int jobCount = scanner.nextInt();

        // create arr of jobs
        Job[] jobs = new Job[jobCount];

        // take input and store in jobs array
        for (int i = 0; i < jobCount; i++) {
            String companyName = scanner.next();
            String role = scanner.next();
            double reqPercentage = scanner.nextDouble();
            int maxBacklogs = scanner.nextInt();
            int reqGraduationYear = scanner.nextInt();

            int reqSkillCount = scanner.nextInt();
            String[] requiredSkill = new String[reqSkillCount];

            for (int j = 0; j < reqSkillCount; j++) {
                requiredSkill[i] = scanner.next();
            }

            // store job one by one 
            jobs[i] = new Job(
                    companyName,
                    role,
                    reqPercentage,
                    maxBacklogs,
                    reqGraduationYear,
                    requiredSkill
            );

        }

        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");

        System.out.println();
        System.out.println("Candidate : " + candidate.getName());
        System.out.println("Company   : " + job.getCompany());
        System.out.println("Role      : " + job.getRole());
        System.out.println();

        // create obj of EligibilityChecker.
        EligibilityChecker checker = new EligibilityChecker();

        // call check method by passing candidate ,job ref and storing in value.
        boolean eligible = checker.check(candidate, job);

        System.out.println();

        // check eligibility and print.
        if (eligible) {
            System.out.println("Final Result : ELIGIBLE");
        } else {
            System.out.println("Final Result : NOT ELIGIBLE");
        }

        System.out.println("================================");

        scanner.close();
    }
}
