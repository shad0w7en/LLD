package model;

public class User{
    private String userid;
    private String name;
    private String license;

    public User(String userid, String name, String license) {
        this.userid = userid;
        this.name = name;
        this.license = license;
    }

    public String getUserid() {
        return userid;
    }

    public String getName() {
        return name;
    }

    public String getLicense() {
        return license;
    }
    
}