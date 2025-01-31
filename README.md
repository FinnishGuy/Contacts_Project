# Contacts_Project

**Overview**
- ContactsApp is a simple command-line application for managing contacts. It lets users add, view, remove, and update contact details, all stored - in a contacts.csv file. Any changes made to contacts are saved immediately, ensuring the data is always up to date.

____________________________________________________________________________________


**Installation & Setup**

- Before running the application, make sure you have:
-- Java Development Kit (JDK) 8 or later
-- A command-line terminal or a Java-compatible IDE

- Running the Application
-- Download or clone the repository.
-- Open a terminal and navigate to the project folder.

-- Compile the Java files:
--- cd src/ && javac *.java

-- Run the program:
--- cd src/ && java ContactsApp

____________________________________________________________________________________


Features
1. Add a Contact
- Enter a new contact’s details, including name, phone number, email, and address.
- The contact is immediately saved to contacts.csv.

2. View Contacts
- Displays all saved contacts from the CSV file.

3. Remove a Contact
- Deletes a contact based on their ID.
- The CSV file is updated to reflect the change.

4. Update a Contact
- Allows updating any existing contact’s details.

5. Exit
- Closes the application.

- How the Data is Stored
-- Contacts are saved in contacts.csv in the following format:
--- ID, First Name, Last Name, Phone Number, Address, Email

----Example:
-----12345, John, Doe, 987-6543210, Kuntokatu 3, john.doe@tuni.fi


- The file is updated every time a contact is added, removed, or modified.

____________________________________________________________________________________


Using the Application
- Run the program.

-- Choose an option from the menu:
//////////////////////////////////////////

----------------------------------  
1. Add contact  
2. Read contacts  
3. Remove contact  
4. Update contact  
5. Exit  
----------------------------------  
Enter your choice:  

//////////////////////////////////////////

-- Follow the prompts to manage contacts.

____________________________________________________________________________________


Error Handling
- If you enter an invalid menu option, the program will ask you to try again.
- If you try to update or remove a contact that doesn’t exist, you’ll see an error message.


Author
- Simo Myllyniemi