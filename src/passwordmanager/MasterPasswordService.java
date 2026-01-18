package passwordmanager;

import java.io.*;

import javax.management.RuntimeErrorException;

public class MasterPasswordService{

    private static final String FILE_NAME="master.key";

    private boolean masterPasswordSet=false;

    private String masterPasswordHash;
    private String masterPasswordSalt;

    public MasterPasswordService(){
        loadFromFile();
    }

    public boolean isMasterPasswordSet(){
        return masterPasswordSet;
    }

    public void setMasterPassword(String masterPassword){
        
        String salt=SecurityUtils.generateSalt();

        String hash=SecurityUtils.hashPassword(masterPassword, salt);

        this.masterPasswordSalt=salt;
        this.masterPasswordHash=hash;
        this.masterPasswordSet=true;

        saveToFile();
    }

    public boolean verifyMasterPassword(String inputPassword){
        
        if(!masterPasswordSet){
            return false;
        }

        String inputHash=SecurityUtils.hashPassword(inputPassword, masterPasswordSalt);

        return inputHash.equals(masterPasswordHash);
    }

    private void saveToFile(){
        try(BufferedWriter writer=new BufferedWriter(new FileWriter(FILE_NAME))){
            writer.write("salt=" + masterPasswordSalt);
            writer.newLine();
            writer.write("hash=" + masterPasswordHash);
        } catch(IOException e){
            throw new RuntimeException("Failed to save master password");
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
                if(line.startsWith("salt=")){
                    masterPasswordSalt=line.substring(5);
                }else if(line.startsWith("hash=")){
                    masterPasswordHash=line.substring(5);
                }
            }
            masterPasswordSet=true;
        } catch(IOException e){
            throw new RuntimeException("Failed to load master password");
        }
    }
}