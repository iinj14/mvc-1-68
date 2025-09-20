import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserRepo {
    private List<UserModel> users = new ArrayList<>();

    public UserRepo(String file) {
        getAllUsers(file);
    }
    public List<UserModel> getAllUsers(String file) {
        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine(); 
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 3) {
                    String studentId = data[0].trim();
                    String password = data[1].trim();
                    String role = data[2].trim();

                    users.add(new UserModel(studentId, password, role));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
     public boolean validateUser(String username, String password) {
        for (UserModel u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return true;
            }
        
        }
        return false;
    }
    
    
}
