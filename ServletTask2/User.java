package ServletTask2;

public class User {
    private int id;
    private String uname;
    private String password;
    private String role;
    private long mobilenum;
    private String location;

    public User(int id, String uname, String password, String role, long mobilenum, String location) {
        this.id = id;
        this.uname = uname;
        this.password = password;
        this.role = role;
        this.mobilenum = mobilenum;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public long getMobilenum() {
        return mobilenum;
    }

    public void setMobilenum(long mobilenum) {
        this.mobilenum = mobilenum;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
