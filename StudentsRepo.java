
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StudentsRepo {
    private List<StudentsModel> students = new ArrayList<>();

    public StudentsRepo(String stdfile) {
        getAllStudents(stdfile);
    }
    public List<StudentsModel> getAllStudents(String stdfile) {
        
        try (BufferedReader br = new BufferedReader(new FileReader(stdfile))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 7) {
                    String stdId = data[0].trim();  
                    String prefix = data[1].trim();
                    String firstName = data[2].trim();
                    String lastName = data[3].trim();
                    String birthDate = data[4].trim();
                    String school = data[5].trim();
                    String email = data[6].trim();

                    students.add(new StudentsModel(stdId, prefix, firstName, lastName, birthDate, school, email));


                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }
    public StudentsModel findById(String stdId) {
        
        for(StudentsModel s : students){
             
            if(s.getStdId().equals(stdId)){
                return s;
            }
        }
        return null;
    }
 
    
    
}

    

