
// --------------------------------------------------------------------
// Assignment 4
// Written by: Abderaouf Maouda(40329397)
// For COMP 248 Section V 2244 – Winter 2025
// --------------------------------------------------------------------

//Description of the program:
/*
This program manage flights.It allows defining a flight,adding a pilot,adding crew members
registering passengers,updating their charges.
 */
import java.util.Scanner;

public class FlightDriver {
    public static void main(String[] args) {

        //Displaying a header to let the user understand the program
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("|         Simple Flight's Management System (SFMS)       |");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println(" ");


        Scanner sc = new Scanner(System.in);
        String choice;
        boolean isActive = true;
        Flight flightObj = new Flight();


        //Displaying menu options
        System.out.println("Code -> Description");
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("101 -> Define the Flight");
        System.out.println("102 -> Add Pilot to the Flight");
        System.out.println("103 -> Add Flight Attendants to the Flight");
        System.out.println("104 -> Register Passenger to the Flight");
        System.out.println("105 -> Deregister Flight Attendant (s) and/or Passenger (s)");
        System.out.println("106 -> Enter/Update Passengers) Charges");
        System.out.println("107 -> Display Passengers' Statistics");
        System.out.println("108 -> Display Flight Statistics");
        System.out.println("109 -> Display Charge sheet");
        System.out.println("110 -> Exit");
        System.out.println();
        System.out.print("Please enter a Code, from the aforementioned, that corresponds to your task: ");

        do {
            choice = sc.nextLine();

            switch (choice) {
                //method that define the flight
                case "101":
                    code101(flightObj, sc);
                    break;
                //method  that add a pilot
                case "102":
                    code102(flightObj, sc);
                    break;
                //method that ad flight attendants
                case "103":
                    code103(flightObj, sc);
                    break;
                //method that register passengers
                case "104":
                    code104(flightObj, sc);
                    break;
                //method that deregister attendants/passengers
                case "105":
                    code105(flightObj, sc);
                    break;
                // method that update passenger charges
                case "106":
                    code106(flightObj, sc);
                    break;
                //method that display passenger stats
                case "107":
                    code107(flightObj, sc);
                    break;
                //method that display flight statistics
                case "108":
                    System.out.println();
                    flightObj.flightStats();
                    break;
                //method that display charge sheet
                case "109":
                    System.out.println();
                    flightObj.chargeSheet();
                    break;
                //Exit message
                case "110":
                    System.out.println("Simple SFMS >>> Exiting...");
                    System.out.println("Thank you for fostering our Simple Flights Management System (SMS).");
                    isActive = false;
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid input. Please enter a valid menu code.");
            }

            System.out.print("Kindly continue by entering a Code, from the menu above, that corresponds to your task: ");

        } while (isActive);
        System.out.println(" ");
        System.out.println("Thank you for fostering our Simple Flights Management System (SMS).");

        //close scanner
        sc.close();
    }
    //All the method used to perform this program
    public static void code101(Flight flightObj, Scanner sc) {
        System.out.println("--- Define Flight ---");
        System.out.println("Enter flight information (name code permit): ");
        String input = sc.nextLine();
        System.out.println();
        String flightInfo = input.trim();
        //Separate the string in 3 parts
        String[] flightData = flightInfo.split(" ");
        String name = flightData[0];
        String code = flightData[1];
        String permit = flightData[2];

        //Uptdate flight object
        flightObj.setFlightName(name);
        flightObj.setFlightCode(code);
        flightObj.setFlightPermit(permit);
        System.out.print("Successfully Operation!  ");
    }

    public static void code102(Flight flightObj, Scanner sc) {
        System.out.println("...Add the pilot to the flight");
        System.out.println("...................................");
        System.out.println("Enter the pilot's information (EmployeeID FirstName LastName) as a single-line entry:");
        String pilot = sc.nextLine();
        String in = pilot.trim();
        //Separate the String in 3 parts
        String[] pilotInfo = in.split(" ");
        String EmployeeID = pilotInfo[0];
        String FirstName = pilotInfo[1];
        String LastName = pilotInfo[2];
        //Create pilot object that has an employee Id number,a first name and a last name
        Person pilotObj = new Person(EmployeeID, FirstName, LastName);
        flightObj.setPilot(pilotObj);
        System.out.print("Successfully Operation!  ");

    }

    public static void code103(Flight flightObj, Scanner sc) {
        System.out.println();
        System.out.println("...Add Flight Attendants to Flight...");
        System.out.println("....................................................");
        System.out.println("Enter Flight Attendant(s) information (ID1,FirstName1,LastName1;ID2,FirstName2,LastName2):");
        String attendantInfo = sc.nextLine();
        String input = attendantInfo.trim();
        //Creating the person object  with the inStrToPersonArr method
        Person[] attendants = Person.inStrToPersonArr(input);
        //Storing the person object with the appendToPersonArr method
        String result=flightObj.appendToPersonArr(attendants, 103);
        System.out.println(result);
    }
//Same thing as the previous method but with passenger
    public static void code104(Flight flightObj, Scanner sc) {
        System.out.println();
        System.out.println("...Add passenger to Flight...");
        System.out.println("....................................................");
        System.out.println("Enter Passenger(s) information (ID1,FirstName1,LastName1;ID2,FirstName2,LastName2):");
        String attendantInfo = sc.nextLine();
        String input = attendantInfo.trim();
        Person[] passenger = Person.inStrToPersonArr(input);//We created the person object we now need to store it
        String result= flightObj.appendToPersonArr(passenger, 104);
        System.out.println(result);
    }

    public static void code105(Flight flightObj, Scanner sc) {//It is not printing empty ..... everytime
        System.out.println("...Deregister Flight Attendant(s) and/or Passenger(s）... ");
        System.out.println(".......................................................");

        System.out.println("Enter '103' to deregister Flight Attendant(s) and '104' to deregister Passenger(s):");
        int mode = Integer.parseInt(sc.nextLine());

        System.out.println("Enter information of entities(ID1;ID2): ");
       String entries= sc.nextLine();
//Method to delete a Person(passenger or flight attendant)
        String result=flightObj.deleteFromPersonArr(entries, mode);
        System.out.println(result);
    }

    public static void code106(Flight flightObj, Scanner sc) {
        System.out.println("...Enter/Update Passenger(s) charges...");
        System.out.println("....................................");
        System.out.println("Enter Passenger's Changes (ID1,Charge1;ID2,Charge2):");
        String input = sc.nextLine();
        //Separate the String input to have every Id Number and then depending on the ID update the charges
        String result=flightObj.updatePersonCharge(input, 106);
        System.out.println(result);


    }
//Display flight information
    public static void code107(Flight flightObj, Scanner sc) {
        Person[] flightAttendants = flightObj.getFlightAttendant();
        Person[] passenger = flightObj.getPassenger();
        System.out.println();
        System.out.println();
        System.out.println("...Display Passengers' Statistics...");
        System.out.println("................................... ");
        System.out.println(flightObj);
        System.out.println("pilot:Capt. " + flightObj.getPilot());
        System.out.println("Flight Attendants: " + flightAttendants.length + " " + "Flight Attendant(s)");
        System.out.println("The number of passengers registered with the flight: " + passenger.length + " passengers");

        System.out.println(".............................");
        for (int i = 0; i < passenger.length; i++) {
            System.out.println(i + 1 + ". " + passenger[i]);

        }
        System.out.println(".............................");
    }


}




