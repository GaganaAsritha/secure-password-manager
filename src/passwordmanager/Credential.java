package passwordmanager;

public class Credential{
    private String site;
    private String username;
    private String passwordHash;
    private String salt;

    public Credential(String site,String username,String passwordHash,String salt){
        this.site=site;
        this.username=username;
        this.passwordHash=passwordHash;
        this.salt=salt;
    }

    public String getSite(){
        return site;
    }

    public String getUsername(){
        return username;
    }

    public String getPasswordHash(){
        return passwordHash;
    }

    public String getSalt(){
        return salt;
    }
}