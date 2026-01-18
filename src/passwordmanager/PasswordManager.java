package passwordmanager;
import java.util.Scanner;

public class PasswordManager {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        MasterPasswordService masterService=new MasterPasswordService();

        if(!masterService.isMasterPasswordSet()){
            System.out.println("No master password found.");
            System.out.println("Set a new master password:");

            String masterpassword=scanner.nextLine();
            masterService.setMasterPassword(masterpassword);

            System.out.println("Master password set successfully.");
            System.out.println("Proceedig to verification...");
        }

        System.out.print("Enter master password to continue:");
        String input=scanner.nextLine();

        if(masterService.verifyMasterPassword(input)){
            System.out.println("Access granted.");

            CredentialStore credentialStore=new CredentialStore();

            System.out.println("\n---Menu---");
            System.out.println("1.Add Credential");
            System.out.println("2.View Credential");
            System.out.println("3.Exit");
            System.out.println("Choose an option: ");

            int choice=Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Enter site name:");
                    String site=scanner.nextLine();

                    System.out.println("Enter username:");
                    String username=scanner.nextLine();

                    System.out.println("Enter password:");
                    String password=scanner.nextLine();

                    String salt=SecurityUtils.generateSalt();
                    String hash=SecurityUtils.hashPassword(password, salt);

                    Credential credential=new Credential(site,username,hash,salt);

                    credentialStore.addCredential(credential);

                    System.out.println("Credential added successfully.");
                    break;
                case 2:
                    System.out.println("Enter site name to view:");
                    String searchSite=scanner.nextLine();

                    Credential found=credentialStore.getCredential(searchSite);

                    if(found!=null){
                        System.out.println("\nCrredential found:");
                        System.out.println("Site: " + found.getSite());
                        System.out.println("Username: " + found.getUsername());
                        System.out.println("Password: [PROTECTED]");
                    }else{
                        System.out.println("No credential found for this site.");
                    }
                    break;
                case 3:
                    System.out.println("Exiting....");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }else{
            System.out.println("Access denied.");
        }

        scanner.close();
    }
}
