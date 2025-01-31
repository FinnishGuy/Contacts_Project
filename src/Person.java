import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Person class to store contact information
 */
public class Person{
    public String id = "";
    public String fName = "";
    public String lName = "";
    public String pNumber = "";
    public String address = "";
    public String eMail = "";
    
    /**
     * Constructor for the Person class
     * 
     * @param id unique identifier for the person
     * @param fName first name of the person
     * @param lName last name of the person
     * @param pNumber phone number of the person
     * @param address address of the person
     * @param eMail email of the person
     */
    public Person(String id, String fName, String lName, String pNumber, String address, String eMail){
        this.id = id;
        this.fName = fName;
        this.lName = lName;
        this.pNumber = pNumber;
        this.address = address;
        this.eMail = eMail;
    }

    /**
     * Constructor for the Person class
     * 
     * @return csvInfo csv string to create a person object
     */
    public String getCsv(){
        return this.id + "," + this.fName + "," + this.lName + "," + this.pNumber + "," + this.address + "," + this.eMail;
    }

    /**
     * Method to save the person object to a file
     */
    public void saveToFile(){
        String csvInfo = getCsv();
        try{
            FileWriter fW = new FileWriter("contacts.csv", true);
            BufferedWriter bW = new BufferedWriter(fW);
            bW.write(csvInfo);
            bW.newLine();
            bW.close();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}