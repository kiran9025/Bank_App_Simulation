package Bank;

public class Users {
    private String username;
    private String password;


    public String getUsername(){
        return this.username;
    }
    public void setUsername(String username){
        if(username != null) {
            this.username = username;
        }
    }
    public String getPassword(){
        return this.password;
    }
    public void setPassword(String password){
        if(password != null && password.length() > 6){
            this.password = password;
        }
    }
    public String toString(){
        return String.format("%s", username);
    }


}