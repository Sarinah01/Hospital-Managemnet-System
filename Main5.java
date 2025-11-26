import java.util.*;
public class Main5 {
    public static void main(String args[]){
    
        //keeping a loop so tht the system works continuously!
        int choice;
        Scanner sc = new Scanner(System.in);    
        System.out.println("----------Welcome to the Hospital Management System-------------");
        System.out.println("The System offers the following services:");
        System.out.println("1]Patient Registration and Managemnet  \n2]Doctor Related Details \n3]Appointment Scheduling and Management \n4]Billing\n5]Exit");
        

        //Patient info:
       
        Patient[] patientList = new Patient[3]; // Initially, set the array size to 2
        int patientCount = 3;//trcaks the patient number
        Patient p1 = new Patient();
		Doctor d1 = new Doctor();

        //Adding-Default  Patient Details:
        //Patient1 Details:
        String[] name11 = { "Arjun Kumar","Ravi Patel", "Sophia Brown"};
        String[] mobile = {"9876543210", "9988776655", "8899776655"};
        String[] gender = {"male","male" , "female"};
        String[] bldgrp = {"A+", "B+", "AB+"};
        String[] insurance = {"yes", "no","yes"};


        for(int i = 0; i < patientList.length; i++){
            patientList[i] = new Patient();
            patientList[i].name = name11[i];
            patientList[i].contact = mobile[i];
            patientList[i].genderP = gender[i];
            patientList[i].insurancePolicy = insurance[i];
        }


		//Doctor info:
		Doctor[] doctorList = new Doctor[3];
        doctorList[0] = new Doctor("Dr. John Smith", "Morning", 500);
        doctorList[1] = new Doctor("Dr. Alice Green", "Evening", 400);
        doctorList[2] = new Doctor("Dr. David Miller", "24-7", 600);


       //do{
       while(true){
        System.out.println("Enter your choice");
        choice = sc.nextInt();

        if(choice < 1 || choice> 5){
            System.out.println("Invalid Number choosen!Please retry again!");
           
        }
        else{
            switch(choice){
                case 1 : System.out.println("Welcome, You have selected the Patient Registration and Managemnet");
                p1.patientMethods(patientList , patientCount);
                break;

                case 2 : System.out.println("Welcome, You have selected the Doctor Related Details:");
				d1.doctorCase(doctorList);
                break;

                case 3 : System.out.println("Welcome, You have selected the Appointment Booking:");
                break;

                case 4 : System.out.println("Welcome, You have selected the Billing Section:");
                break;    

                case 5 : System.out.println("----Exiting the System----");
                return;    

                default:System.out.println("Invalid choice!");
                break;
            }
        }
    }
    //}while(choice !=5);
    
}  
}//main class ends


//patient class:
class Patient{

    //instance:
     int patientId;
     String name;
     int age;
     String  genderP, insurancePolicy, contact , bloodGrp;
     
    
     Patient(){
        //default;
     }

     //default constructor:
     Patient(int patientId, String name, int age, String genderP, String contact) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.genderP = genderP;
        this.contact = contact;
    }




    //choice of the user:
    Scanner sc = new Scanner(System.in);
    int choiceP;
	boolean check = true;

    //creating the main patient method:
    void patientMethods(Patient[] patientList , int patientCount){
        System.out.println("We can help you with the following:");
        System.out.println("1]Add patient Details\n2]View All patient Details\n3]Search Specific Patient\n4]Exit");

          //do{
            System.out.println("Enter your choice");
             choiceP = sc.nextInt();

            if(choiceP < 1 || choiceP > 4){
                System.out.println("Invalid Number choosen!Please retry again!");
           
            }
            else{
                    switch(choiceP){
                    case 1 : System.out.println("Welcome, You have selected the Add Patient Details Option!");
                    addPatient(patientList, patientCount);
                    break;

                    case 2 : System.out.println("Welcome, You have selected viewing All Patient Related Details!");
                    displayall(patientList, patientCount);
                    break;

                    case 3 : System.out.println("Welcome,");
                    searchPatient(patientList , patientCount);
                    break;

                }
            }
         //}while(check == false);

        
        

    }

        //creating ADD_PATIENT METHODS:
        void addPatient(Patient[] patientList,int patientCount){
        Scanner sc = new Scanner(System.in);

            
        // Check if the array is full and resize if necessary
			if (patientCount == patientList.length) {
				Patient[] newArray = new Patient[patientList.length + 1];  // Increase size by 1
				for (int i = 0; i < patientList.length; i++) {
					newArray[i] = patientList[i];
				}
				patientList = newArray;  // Point patientList to the new array
			}

            Patient obj = new Patient();
            System.out.print("Enter Patient Name: ");
            obj.name = sc.next();
            System.out.print("Enter Patient Age: ");
            obj.age = sc.nextInt();
            System.out.print("Enter Patient Gender: ");
            obj.genderP = sc.next();
            //genderValidate(genderP);
            System.out.print("Enter Patient Contact: ");
            obj.contact = sc.next();
            //validateContact(contact);
            System.out.print("Enter Patient Blood Group: ");
            obj.bloodGrp = sc.next();
            System.out.print("Do you have Insurance Policy:(Enter yes or No) ");
            obj.insurancePolicy = sc.next();

            //Add new patient to array of objects:
            patientList[patientCount] = obj;
			patientCount++;

            System.out.println("Patient added Succesfully!");
			

            System.out.println("Do you want to view all the details of the patient:");
            String ans = sc.next();
            if(ans.trim().equalsIgnoreCase("yes")){
                displayall(patientList , patientCount);
            }
      }
	  
      //Display patient method:
        void displayall(Patient[] patientList ,int patientCount){
            System.out.println("Dispalying you all the details of the Customers:");
            for(int i = 0; i < patientList.length ; i++){
            
                System.out.println("The patient name is: " + patientList[i].name);
                System.out.println("Gender = " + patientList[i].genderP);
                System.out.println("Age =  " + patientList[i].age);
                System.out.println("Contact =  " + patientList[i].contact);
                System.out.println("Blood Group =  " + patientList[i].bloodGrp);
                System.out.println("Insurance Policy Status = " + patientList[i].insurancePolicy);
                System.out.println();
                System.out.println("-----------------------------------");
            }
        }

        //Individual Data display:
        void displayPatient(Patient patient) {
            System.out.println("Patient Details:");
            System.out.println("Name: " + patient.name);
            System.out.println("Age: " + patient.age);
            System.out.println("Gender: " + patient.genderP);
            System.out.println("Contact: " + patient.contact);
            System.out.println("Blood Group: " + patient.bloodGrp);
            System.out.println("Insurance Policy: " + patient.insurancePolicy);
            System.out.println("-----------------------------------");
        }
       

        //Search Method::
        void searchPatient(Patient[] patientList , int patientCount){
            System.out.println("Search the Patient by:\n1]Name\n2]Contact\n3]Exit");
            int searchChoice = sc.nextInt();

            switch(searchChoice){
                case 1 : System.out.println("Enter Patient Name");
                String searchName = sc.next();
                boolean foundName = false;

                for(int i = 0 ; i < patientCount; i++){
                    if(patientList[i].name.equalsIgnoreCase(searchName)){
                        //Patient found:
                        System.out.println("Patient found!");
                        displayPatient(patientList[i]);
                        foundName = true;
                        break;
                    }
                }

                 if (!foundName) {
                    System.out.println("Patient with name '" + searchName + "' not found.");
                    
                    System.out.println("Do you want to add new patient:");
                    String ans = sc.next();
                    if(ans.trim().equalsIgnoreCase("yes")){
                        addPatient(patientList , patientCount);
                    }
                }

                break;


                case 2 :System.out.println("Enter Patient Contact Number:");
                String searchContact = sc.next();
                boolean foundContact = false;

                for(int i = 0 ; i < patientCount; i++){
                    if(patientList[i].contact.equalsIgnoreCase(searchContact)){
                        //Patient found:
                        System.out.println("Patient found!");
                        displayPatient(patientList[i]);
                        foundContact = true;
                        break;
                    }
                }

                 if (!foundContact){
                    System.out.println("Patient with contact " + searchContact + "' not found.");
                    
                    System.out.println("Do you want to add new patient:");
                    String ans = sc.next();
                    if(ans.trim().equalsIgnoreCase("yes")){
                        addPatient(patientList , patientCount);
                    }
                }

                break;
				
				
				case 3 : System.out.println("--Exiting the System----");
				return;

            }
            
        }
		
}
     
//class Doctor:
class Doctor{

     String name , timings;
     double consultationFee;
	 
	 Doctor(){
	 }

     Doctor(String name, String timings, double consultationFee) {
        this.name = name;
        this.timings = timings;
        this.consultationFee = consultationFee;
    }

	void doctorCase(Doctor[] doctorList){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your choice:\n1]Display Doctor Availability \n2]Exit");
        int choiceD = sc.nextInt();

		switch(choiceD){
            case 1 : System.out.println("Welcome, You have selected the see Doctor Details Option!");
                    displayDoctor(doctorList);
                    break;
            case 2 : System.out.println("--Exiting the System----");
			return;
        }
	}

    void displayDoctor(Doctor[] doctorList){
        for(int i = 0; i < doctorList.length ;i++){
            System.out.println(i+1 + ". " + doctorList[i].name + " --  " +  doctorList[i].timings + " -->  Consultation Fee  Rs." + doctorList[i].consultationFee );
        }
    }
}//doctor class ends--