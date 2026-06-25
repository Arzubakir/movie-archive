/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author arzubakir
 */
public class User { 
    private int userId;
    private String username;
    private String password;
    private int userType;
    private String email;

    public User(int userId, String username, String password, int userType, String email) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.userType = userType;
        this.email = email;
    }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public int getUserType() { return userType; }
    public String getEmail() { return email; }
    
}
