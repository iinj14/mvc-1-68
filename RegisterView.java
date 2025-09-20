
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RegisterView {
    Scanner sc = new Scanner(System.in);
    public RegisterView() {
    }

    public String[] userInput() {   
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        String []userInput = {username,password};
        return userInput;
    }

    public void loginSuccess() {
        System.out.println("Login Success");
    }
    public void loginFail() {
        System.out.println("Login Fail");
    }

    public void printProfile(StudentsModel student) {
        if(student == null){
            System.out.println("Student record not found!");
            return;
        }
        System.out.println("---- Student Profile ----");
        System.out.println("Student ID : " + student.getStdId());
        System.out.println("Name       : " + student.getPrefix() + " " + student.getFirstName() + " " + student.getLastName());
        System.out.println("Birth Date : " + student.getBirthDate());
        System.out.println("School     : " + student.getSchool());
        System.out.println("Email      : " + student.getEmail());
        System.out.println("-------------------------");
    }
   

    public void showAvailableSubjects(List<SubjectsModel> subjects) {
        System.out.println("---- Available Subjects ----");
        for (SubjectsModel s : subjects) {
            System.out.printf("%d : %s | Credit: %d | Teacher: %s | Enrolled: %d/%d\n",
                              s.getSubId(), s.getSubName(), s.getCredit(), s.getTeacher(),
                              s.getEnrolledNum(), s.getMaxRecruit());
        }
        System.out.println("----------------------------");
    }

    public int selectSubject() {
        System.out.print("Enter subject ID to register: ");
        return sc.nextInt();
    }

    public void registerSuccess(String subName) {
        System.out.println("Successfully registered: " + subName);
    }

    public void registerFail() {
        System.out.println("Cannot register subject" );
    }

    
}
