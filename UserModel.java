public class UserModel{
    String username;
    String password;
    String role;
    
    public UserModel(String stdId ,String password,String role ) {     
        this.username = stdId;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
    
    
    
}
