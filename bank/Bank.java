package bank;

class Account { 
    public String name;
    protected String email;
    private String password;

    //getters n setters for accessing the private info

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String pass) {
        this.password = pass;
    }
}

public class Bank {
    public static void main(String args[]) {
        Account a1 = new Account();
        a1.name = "Sharon";
        a1.email = "sharonverma@gmail.com";
        a1.setPassword("abcd");
        
        System.out.println(a1.getPassword());
    }
}
