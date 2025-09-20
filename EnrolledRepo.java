import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class EnrolledRepo {

    public static void loadEnrollment(String filename, StudentsRepo sp) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine(); 

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 2) {
                    String stdId = data[0].trim();
                    int subId = Integer.parseInt(data[1].trim());

                    
                    StudentsModel student = sp.findById(stdId);
                    if (student != null) {
                        student.enrollSubject(subId); 
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
