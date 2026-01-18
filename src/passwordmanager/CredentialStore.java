package passwordmanager;

import java.util.HashMap;
import java.util.Map;
import java.io.*;

public class CredentialStore{

    private static final String FILE_NAME="credentials.db";
    private HashMap<String,Credential> store=new HashMap<>();

    public CredentialStore(){
        loadFromFile();
    }

    public void addCredential(Credential credential){
        store.put(credential.getSite(),credential);
        saveToFile();
    }

    public Credential getCredential(String site){
        return store.get(site);
    }

    private void saveToFile(){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(FILE_NAME))){
            for(Credential c:store.values()){
                writer.write(
                    c.getSite() + "|" +
                    c.getUsername() + "|" +
                    c.getSalt() + "|" +
                    c.getPasswordHash()
                );
                writer.newLine();
            }
        } catch(IOException e){
            throw new RuntimeException("Failed to save credentials");
        }
    }

    private void loadFromFile(){
        File file=new File(FILE_NAME);
        if(!file.exists()){
            return;
        }

        try(BufferedReader reader=new BufferedReader(new FileReader(file))){
            String line;
            while((line=reader.readLine())!=null){
                String[] parts=line.split("\\|");

                String site=parts[0];
                String username=parts[1];
                String salt=parts[2];
                String hash=parts[3];

                Credential credential=new Credential(site, username, hash, salt);
                
                store.put(site, credential);
            }
        } catch(IOException e){
            throw new RuntimeException("Failed to load credentials");
        }
    }
}