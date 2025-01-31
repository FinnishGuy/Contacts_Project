    import java.io.*;
    import java.util.Scanner;
    import java.util.List;
    import java.util.ArrayList;
    import java.util.Iterator;

    /**
     * ContactsApp
     * 
     * Simple command-line based application for managing contacts.
     * Allows users to add, read, remove and update contacts.
     * 
     * Contacts are stored in a "Contacts.csv" file.
     * The CSV file is being updated live when a contact is added, removed or updated.
     */
    public class ContactsApp{
        
        /**
         * Scanner object for reading user input
         */
        private static Scanner sc = new Scanner(System.in);

        /**
         * List used to store contacts to make it easier to manage.
         */
        private static List<Person> contacts = new ArrayList<Person>();


        /**
         * Default constructor for the class
         */
        public ContactsApp(){
            // Empty constructor
        }

        /**
         * Main method for the ContactsApp
         * 
         * @param args command line arguments
         */
        public static void main (String [] args) {
            readFile();

            while (true){
                System.out.println("\n\n"+
                "---------------------------------- \n"+
                "1. Add contact \n" +
                "2. Read contacts \n" +
                "3. Remove contact \n"+
                "4. Update contact \n"+
                "5. Exit \n"+
                "---------------------------------- \n"+
                "Enter your choice: ");


                try{
                    int uInput = sc.nextInt();
                    sc.nextLine();
                    System.out.println("\n");

                    switch (uInput){
                        case 1: addPerson(); break;
                        case 2: readContacts(); break;
                        case 3: removePerson(); break;
                        case 4: updatePerson(); break;
                        case 5:
                            System.exit(0);
                            break;

                        default:
                            System.out.println(
                                "----------------------------------\n"+
                                "Invalid choice. \n"+
                                "----------------------------------\n");
                            break;
                    }
                } catch (Exception e){
                    System.out.println(
                        "----------------------------------\n"+
                        "Input a number between 1-5 \n"+
                        "----------------------------------\n");
                    
                }
            }
        }


        /**
         * Reads the contacts from the CSV file and adds them to the contacts list.
         */
        private static void readFile(){

            try{
                File contactsFile = new File("contacts.csv");
                if (!contactsFile.exists()){
                    contactsFile.createNewFile();
                }

                BufferedReader bR = new BufferedReader(new FileReader("contacts.csv"));
                String line = "";

                while ((line = bR.readLine()) != null){
                    String[] info = line.split(","); // Split the line by commas and account for spaces.
                    Person p = new Person(info[0], info[1], info[2], info[3], info[4], info[5]);

                    contacts.add(p);
                }

                bR.close();
            } catch (IOException e){
                e.printStackTrace();
            }
        }


        /**
         * Adds a person to the contacts list and saves the person to the CSV file.
         * 
         * @return The person that was added.
         */
        private static Person addPerson(){

            System.out.println(
                "---------------------------------- \n"+
                "Enter information for the person: "+
                "(Leave empty if you want to return) \n"+
                "(Finnish personal ID, First name, Last name, Phone number, Home address, eMail), remember to seperate them with commas.");
            String uInput = sc.nextLine();
            System.out.println("---------------------------------- \n");

            if (uInput.isBlank()){
                return null;
            }

            String[] info;
            try{
                info = uInput.split(",");
                if (info.length != 6){
                    System.out.println("\n"+
                        "Invalid input. You have to give 6 values \n");
                    getProgressionInput();
                    return null;
                }
            } catch (Exception e){
                e.printStackTrace();
                return null;
            }
            
            Person p = new Person(info[0], info[1], info[2], info[3], info[4], info[5]);
            
            for (Person person : contacts){
                if (person.id.equals(p.id)){
                    System.out.println("\n"+
                        "Person with id " + p.id + " already exists. \n");

                    getProgressionInput();
                    return null;
                }
            }

            contacts.add(p);
            p.saveToFile();

            System.out.println("\n"+
                "Person added successfully. \n");

            getProgressionInput();
            return p;
        }


        /**
         * Reads the contacts from the contacts list and prints them to the console.
         */
        private static void readContacts() {
            
            System.out.println("Contacts: \n");
            
            if (contacts.isEmpty()){
                System.out.println("No contacts found.\n");
                    
                getProgressionInput();
                return;
            }


            for (Person p : contacts){
                System.out.println(p.getCsv());
            }

            System.out.println("\n");
            getProgressionInput();
        }


        /**
         * Removes a person from the contacts list by ID.
         */
        private static void removePerson() {
            System.out.println("Enter id of the person you want to remove: ");
            String id = sc.nextLine();

            Iterator<Person> iterator = contacts.iterator();
            boolean personFound = false;

            while (iterator.hasNext()) {
                Person p = iterator.next();
                if (p.id.equals(id)) {
                    iterator.remove();
                    personFound = true;
                    break;
                }
            }

            if (!personFound) {
                System.out.println("Person with id " + id + " not found.\n");

                getProgressionInput();
                return;
            }

            try {
                FileWriter fW = new FileWriter("contacts.csv");
                BufferedWriter bW = new BufferedWriter(fW);

                for (Person p : contacts) {
                    bW.write(p.getCsv());
                    bW.newLine();
                }

                bW.close();
                fW.close();
                System.out.println("Person removed successfully.\n");
            } catch (IOException e) {
                e.printStackTrace();
            }

            getProgressionInput();
        }


        /**
         * Updates a person in the contacts list by ID.
         */
        private static void updatePerson(){
            
            System.out.println("Enter id of the person you want to update: ");
            String id = sc.nextLine();

            boolean pFound = false;

            for (Person p : contacts){
                if (p.id.equals(id)){
                    pFound = true;
                    
                    System.out.println("\n\n"+
                        "Enter new information for the contact. \n"+
                        "Old information:\n"+
                        p.getCsv() + "\n\n"+
                        "Format: Finnish personal ID, First name, Last name, Phone number, Home address, eMail \n"+
                        "(Leave empty if you don't want to update a specific field.  Remember to press space to leave an empty space.) \n");

                    String uInput = sc.nextLine();
                    if (uInput.equals("")){
                        break;
                    }

                    String[] info;
                    try{
                        info = uInput.split(",");
                        if (info.length != 6){
                            System.out.println("Invalid input.\n"+
                                "Remember to seperate the fields with commas.\n");

                            getProgressionInput();
                            return;
                        }
                    } catch (Exception e){
                        System.out.println("Invalid input.\n"+
                            "Error: " + e.getMessage() + "\n");
                        
                        getProgressionInput();
                        return;
                    }
                    
                    for (int i = 0; i < info.length; i++){
                        if (info[i].isBlank()){
                            info[i] = p.getCsv().split(",")[i];
                        }
                    }

                    p.id = info[0];
                    p.fName = info[1];
                    p.lName = info[2];
                    p.pNumber = info[3];
                    p.address = info[4];
                    p.eMail = info[5];
                    
                    
                    break;
                }
            }

            if (!pFound){
                System.out.println("Contact with id " + id + " not found.");
                return;
            }

            try{
                FileWriter fW = new FileWriter("contacts.csv");
                BufferedWriter bW = new BufferedWriter(fW);

                for (Person p : contacts){
                    bW.write(p.getCsv());
                    bW.newLine();
                }

                bW.close();
            } catch (IOException e){
                e.printStackTrace();
            }

            System.out.println("\n"+
                "Person updated successfully.\n");

            getProgressionInput();
        }

        /**
        * Pauses the program until the user presses enter.
        * Used to give the user time to read the output.
        */
        public static void getProgressionInput(){
            
            System.out.println("Enter enter to continue.");
            sc.nextLine();
        }
    }
