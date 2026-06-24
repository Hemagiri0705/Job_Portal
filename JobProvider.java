 import java.util.ArrayList;
import java.util.Scanner;
 
 public class JobProvider{
    public void addJob(ArrayList<Job> jobs,Scanner sc) {
        JobProvider jobProvider=new JobProvider();
        System.out.println("enter job id");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job role");
        String role=sc.nextLine();
        System.out.println("enter salary in LPA");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job skill");
        String skill=sc.nextLine();
        System.out.println("enter company");
        String Company=sc.nextLine();
        System.out.println("enter the year");
        int year=sc.nextInt();
        jobs.add(new Job(id,role,salary,skill,Company,year));
        System.out.println("job added successfully");
        System.out.println("-----------------------------");
    }
    public void viewJobs(ArrayList<Job> jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(Job j:jobs){
            j.viewJob();
        }
    }
    public void viewApplicants(ArrayList<ApplicantDetails>applications){
        for(ApplicantDetails ap:applications){
            ap.viewApplicants();
        }
        if(applications.isEmpty()){
            System.out.println("no applications");
            System.out.println("-----------------------------");
        }
    }
 }