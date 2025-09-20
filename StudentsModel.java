import java.util.List;

public class StudentsModel {
    String stdId;
    String prefix;
    String firstName;
    String lastName;
    String birthDate;
    String school;
    String email;
    List<Integer> enrolledSubjects;
    

    public StudentsModel(String stdId, String prefix, String firstName, String lastName, String birthDate, String school, String email) {
        this.stdId = stdId;
        this.prefix = prefix;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.school = school;
        this.email = email;
        
    }

    public String getStdId() {
        return stdId;
    }

    public String getPrefix() {
        return prefix;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getSchool() {
        return school;
    }

    public String getEmail() {
        return email;
    }
     public void enrollSubject(int subId){
        if(!enrolledSubjects.contains(subId)){
            enrolledSubjects.add(subId);
        }
    }

    public boolean hasEnrolled(int subId){
        return enrolledSubjects.contains(subId);
    }

    public List<Integer> getEnrolledSubjects(){
        return enrolledSubjects;
    }

}