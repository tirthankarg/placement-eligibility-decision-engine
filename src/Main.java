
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
            
            // take number of skill and crate array for requiredSkill.
            int reqSkillCount = scanner.nextInt();
            String[] requiredSkill = new String[reqSkillCount];
            
            // store requiredSkills to requiredSkill array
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

        System.out.println("select the job");
        // take input from user to check eligible or not
        int selectedJob = scanner.nextInt();
        
        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");
        System.out.println();
        // print candidate name.
        System.out.println("Candidate : " + candidate.getName());
        System.out.println();
        
        // lop to print all job available
        System.out.println("Available Jobs");
        int i = 1;
        for (Job job : jobs) {
            // print job details 
            System.out.println(i + ". " + job.getCompany() + " - " + job.getRole());
            i++;
        }
        System.out.println();

        // create obj of EligibilityChecker.
        EligibilityChecker checker = new EligibilityChecker();
        
        // call check method by passing candidate ,job ref and storing in value.
        // store output for given candidate and job where eligible or not
        boolean eligible = checker.check(candidate, jobs[selectedJob - 1]);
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
