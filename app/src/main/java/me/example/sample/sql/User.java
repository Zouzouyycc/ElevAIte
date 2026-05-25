package me.example.sample.sql;

public class User {
    private  int id;
    private  String password,confidentiality;
    private  String account;
    public User(String account, String password){
        super();
        this.account = account;
        this.password = password;
    }
    public User(String account, String password, String confidentiality){
        super();
        this.account = account;
        this.password = password;
        this.confidentiality = confidentiality;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfidentiality() {
        return confidentiality;
    }

    public void setConfidentiality(String password1) {
        this.confidentiality = password1;
    }

    public String getAccount() {
        return account;
    }

    public void setASQliteccount(String account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", password='" + password + '\'' +
                ", password1='" + confidentiality + '\'' +
                ", account='" + account + '\'' +
                '}';
    }
}
