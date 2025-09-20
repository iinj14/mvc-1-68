import java.util.ArrayList;
import java.util.List;

import javax.security.auth.Subject;

public class RegisterController {
    RegisterView rv = new RegisterView();
    StudentsRepo sp = new StudentsRepo("studentsRepo.csv");
    SubjectsRepo subjectRepo = new SubjectsRepo("subjectsRepo.csv");
    //SubjectsModel
    
   
    StudentsModel currentStudent;
    List<Integer> enrolledSubjects = new ArrayList<>(); 
   
    
    public RegisterController() {
        String []userInput = rv.userInput();
    
        if(validateUser(userInput[0],userInput[1])){
            StudentsModel student = displayProfile(userInput[0]);
            rv.loginSuccess();
            //rv.printProfile(student);
            EnrolledRepo.loadEnrollment("enrollment.csv", sp);
            checkPrerequisiteSubjects();
           
        }else{            
            rv.loginFail();
        }
              
    }
    public boolean validateUser(String username, String password) {
        UserRepo ur = new UserRepo("userRepo.csv");
        return ur.validateUser(username, password);
    }

    public StudentsModel displayProfile(String stdId){
        StudentsRepo sp = new StudentsRepo("studentsRepo.csv");
        return sp.findById(stdId);
       

    }
  
    private void checkPrerequisiteSubjects() {
        List<SubjectsModel> prerequisiteSubjects = new ArrayList<>();

        for(SubjectsModel s : subjectRepo.getAllSubjects()){
            if(s.getRequiredSubId() != 0){
                prerequisiteSubjects.add(s);
            }           
            
        }
    boolean canRegister = true;    

    for (SubjectsModel s : prerequisiteSubjects) {
        int prereqId = s.getRequiredSubId();

        if (!currentStudent.hasEnrolled(prereqId)) {
            System.out.println("You have not completed prerequisite for subject: " + s.getSubName() +
                               " (Required: " + prereqId + ")");
            canRegister = false;
        }
    }
    if (canRegister) {
        displayRegisterSubjects();
    }
  
    }
     private void displayRegisterSubjects() {
        rv.showAvailableSubjects(getAvailableSubjects());
        int subId = rv.selectSubject();
        SubjectsModel sub = subjectRepo.findById(subId);

        if(sub == null){
            rv.registerFail();
            return;
        }

        if(sub.getRequiredSubId() != 0 && !enrolledSubjects.contains(sub.getRequiredSubId())){
            rv.registerFail();
            //System.out.println("Prerequisite not completed for this subject!");
            return;
        }

        if(sub.register()){
            enrolledSubjects.add(sub.getSubId());
            rv.registerSuccess(sub.getSubName());
        } else {
            rv.registerFail();
            //System.out.println("Subject is full!");
        }
    }

    private List<SubjectsModel> getAvailableSubjects(){
        List<SubjectsModel> available = new ArrayList<>();
        for(SubjectsModel s : subjectRepo.getAllSubjects()){
            if(!enrolledSubjects.contains(s.getSubId())){
                available.add(s);
            }
        }
        return available;
    }
                     
}
