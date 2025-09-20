public class SubjectsModel {
    int subId; 
    String subName;
    int credit;
    String teacher;
    int requiredSubId;
    int maxRecruit;
    int enrolledNum;
    
    public SubjectsModel(int subId, String subName, int credit, String teacher, int requiredSubId, int maxRecruit, int enrolledNum) {
        this.subId = subId;
        this.subName = subName;
        this.credit = credit;
        this.teacher = teacher;
        this.requiredSubId = requiredSubId;
        this.maxRecruit = maxRecruit;
        this.enrolledNum = enrolledNum;
    }

    public int getSubId() {
        return subId;
    }

    public String getSubName() {
        return subName;
    }

    public int getCredit() {
        return credit;
    }

    public String getTeacher() {
        return teacher;
    }
    public int getRequiredSubId() {
        return requiredSubId;
    }   
    public int getMaxRecruit() {
        return maxRecruit;
    }
    public int getEnrolledNum() {
        return enrolledNum;
    }
    public boolean isFull(){
        if (maxRecruit == -1){
            return false;
        }
        return enrolledNum >= maxRecruit;
    }

  
    public boolean register(){
        if(!isFull()){
            enrolledNum++;
            return true; 
        }
        return false;    
    }
    
    
}
