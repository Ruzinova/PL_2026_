package bookcatalog;

public class User {
    private String username;
    private String email;

    public User(String username, String email)
    {
        this.username = username;
        setEmail(email);
    }

    public String getUsername()
    {
        return username;
    }
    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        if (email != null && !email.contains("@"))
        {
            System.out.println("Invalid Email!");
            return;
        }
        this.email = email;
    }
    public void setUsername(String username)
    {
        this.username = username;
    }

    @Override
    public String toString() {
        return username + " (" + email + ")";
    }
}
