import java.util.Scanner;


class emp{

String emp[]=new String[10];

char attendance[]=new char[emp.length];

public void addEmp(Scanner sc){

for(int i=0;i<emp.length;i++){
System.out.println("Enter the EMPLOYEE ID :");
emp[i]=sc.nextLine();
}
}
public void MarkAttendence(Scanner sc){

    System.out.println("---------------------MARKING THE ATTENDENCE----------------");
    

    for(int i=0;i<emp.length;i++){
        System.out.println("is the Emp NO :"+ emp[i]+" is present ? ");
        attendance[i]=sc.next().charAt(0);
    }
}
public void displayAttendance(){
    System.out.println("---------------------EMPLOYEE ATTENDENCE----------------");
    for(int i=0;i<emp.length;i++){
        System.out.println(" The attendace for Emp No : "+emp[i]+" is :"+attendance[i]);
    }

}

public void calculateAttendance(Scanner sc){

    int total_days;
    int attended;
    
    System.out.println("Enter the total number of days (30 or 31 or 29 or 28):");
    total_days=sc.nextInt();

    System.out.println("Enter the number of days attended by the employee:");
    attended=sc.nextInt();

    float attendance_percentage=((float) attended/total_days)*100;

    System.out.println("Your attendance percentage is :" +attendance_percentage+"%");
}
public void SearchEmp(Scanner sc){
    System.out.println("Enter your Employee Id to search :");
    String search=sc.nextLine();
    boolean found=false;

for(int i=0;i<emp.length;i++){
    if(emp[i]!=null && emp[i].equals(search)){
        System.out.println("Employee Id found : "+emp[i]);
        found=true;
        break;
    }
}
if(!found){
    System.out.println("Employee Id not found");
    }
}
}





public class Employee_Attendance {

public static void main(String[] args) {
    
    Scanner sc=new Scanner(System.in);

    emp p=new emp();
    System.out.println("---------------EMPLOYEE ATTENDANCE MANAGEMENT SYSTEM-----------------");

    int choice=-1;

    while(choice!=0){
        System.out.println("Enter Your choice :\n 1. Add Employee \n 2. Mark Attendance \n 3. Display Attendance \n 4. Calculate Attendance Percentage \n 5. Search Employee\n6.Exit");
        choice=sc.nextInt();
        sc.nextLine();

        switch(choice){
            case 1:
                p.addEmp(sc);
                break;
            case 2:
                p.MarkAttendence(sc);
                break;
            case 3:
                p.displayAttendance();
                break;
            case 4:
                p.calculateAttendance(sc);
                break;
            case 5:
                p.SearchEmp(sc);
                break;
            case 6:
                System.out.println("Exiting the program...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice");
        }

    }
 
}
}
