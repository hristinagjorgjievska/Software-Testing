package ui.support;

import java.util.UUID;

public record UserData(String role, String status, String username, String password, String confirmPassword) {

    public static final String PREFIX = "233215";

    public static UserData unique(){
        return new UserData("ESS", "Enabled", PREFIX + UUID.randomUUID().toString().replace("-", "").substring(0, 20), "Password233215","Password233215");
    }

    public UserData withRole(String role){
        return new UserData(role, status, username, password, confirmPassword);
    }

    public UserData withStatus(String status){
        return new UserData(role, status, username, password, confirmPassword);
    }

    public UserData withUsername(String username){
        return new UserData(role, status, username, password, confirmPassword);
    }

    public UserData withPassword(String password){
        return new UserData(role, status, username, password, password);
    }

    public UserData withConfirmPassword(String confirmPassword){
        return new UserData(role, status, username, password, confirmPassword);
    }
}
