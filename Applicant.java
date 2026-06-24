import java.util.ArrayList;
import java.util.Scanner;

public class Applicant {
    public void seekerApplications(ArrayList<ApplicantDetails> applications,Scanner sc) {
        sc.nextLine();
        System.out.println("enter the name");
        String name=sc.nextLine();
        System.out.println("enter the phone number");
        long phno=sc.nextLong();
        sc.nextLine();
        System.out.println("enter the email");
        String email=sc.nextLine();
        System.out.println("enter the passedout year");
        int passedout=sc.nextInt();
        System.out.println("enter the cgpa");
        double cgpa=sc.nextDouble();
        System.out.println("enter the jobid");
        int jobid=sc.nextInt();
        System.out.println("enter the year");
        applications.add(new ApplicantDetails(name,phno,email,passedout,cgpa,jobid));
        System.out.println("job applied successfully");
        System.out.println("-----------------------------------");
    }
    public void filterByYear(ArrayList<Job> jobs,Scanner sc){
        System.out.println("enter year to filter");
        int year=sc.nextInt();
        boolean found=false;
        for(Job j:jobs){
            if(year==j.getYear()){
                j.viewJob();
                found=true;
            }
        }
        if(found==false){
            System.out.println("no jobs found...  ");
            System.out.println("--------------------------------------------");
        }
    }
    
}
