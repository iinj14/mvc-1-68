import java.io.*;
import java.util.*;

public class SubjectsRepo {
    private List<SubjectsModel> subjects = new ArrayList<>();

    public SubjectsRepo(String filename) {
        loadFromCSV(filename);
    }

    private void loadFromCSV(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 7) {
                    int subId = Integer.parseInt(data[0].trim());
                    String subName = data[1].trim();
                    int credit = Integer.parseInt(data[2].trim());
                    String teacher = data[3].trim();
                    int requiredSubId = Integer.parseInt(data[4].trim());
                    int maxRecruit = Integer.parseInt(data[5].trim());
                    int enrolledNum = Integer.parseInt(data[6].trim());

                    subjects.add(new SubjectsModel(subId, subName, credit, teacher, requiredSubId, maxRecruit, enrolledNum));
            
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public SubjectsModel findById(int subId) {
        for (SubjectsModel s : subjects) {
            if (s.getSubId() == subId) {
                return s;
            }
        }
        return null;
    }

    public List<SubjectsModel> getAllSubjects() {
        return subjects;
    }
}
