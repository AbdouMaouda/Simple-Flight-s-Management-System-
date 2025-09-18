
public class Flight {

    //Variables
    private String flightName;
    private String flightCode;
    private String flightPermit;
    private Person pilot;
    private Person[] flightAttendant;
    private Person[] passenger;

    //Constructor
    public Flight() {
        this.flightName = " ";
        this.flightCode = " ";
        this.flightPermit = " ";
        this.pilot = new Person();
        this.flightAttendant = new Person[0];
        this.passenger = new Person[0];
    }

    public Flight(String inFlightName, String inFlightCode, String inFlightPermit,
                  Person inPilot, Person[] inDentalAttend,
                  Person[] inPassenger) {
        this.flightName = inFlightName;
        this.flightCode = inFlightCode;
        this.flightPermit = inFlightPermit;
        this.pilot = inPilot;
        this.flightAttendant = inDentalAttend;
        this.passenger = inPassenger;
    }
//Getter

    public String getFlightName() {
        return flightName;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public String getFlightPermit() {
        return flightPermit;
    }

    public Person getPilot() {
        return pilot;

    }

    public Person[] getFlightAttendant() {
        return flightAttendant;
    }

    public Person[] getPassenger() {
        return passenger;
    }

    //Setter

    public void setFlightName(String flightName) {
        this.flightName = flightName;
    }

    public void setFlightCode(String flightCode) {
        this.flightCode = flightCode;
    }

    public void setFlightPermit(String flightPermit) {
        this.flightPermit = flightPermit;
    }

    public void setPilot(Person pilot) {
        this.pilot = pilot;
    }

    public void setFlightAttendant(Person[] flightAttendant) {
        this.flightAttendant = flightAttendant;
    }

    public void setPassenger(Person[] passenger) {
        this.passenger = passenger;
    }

    //Override Method()

    public String toString() {//    Temporary
        return flightName.toUpperCase() + " " + "(" + flightCode + ")" + ":" + flightPermit;
    }

    //Custom method()
    //Method to stor the person array
    public String appendToPersonArr(Person[] input, int mode) {
        Person[] modes = new Person[0];
        if (mode == 103) {
            modes = flightAttendant;
        }
        if (mode == 104) {
            modes = passenger;
        }
        String result = "";
        boolean isDuplicate = false;
        int count = 0;
        Person[] newPerson = new Person[input.length];


        for (int i = 0; i < input.length; i++) {
            isDuplicate = false;

            for (Person existingPerson : modes) {
                if (input[i].equals(existingPerson)) {
                    isDuplicate = true;
                    break;
                }
            }
            for (int j = 0; j < i; j++) {
                if (input[i].equals(input[j])) {
                    isDuplicate = true;

                }
            }

            if (isDuplicate) {
                result += "Already Exists: " + input[i] + ";\n";
            } else {
                result += "Successfully added: " + input[i] + ".\n";
                newPerson[count++] = input[i];

            }
        }

        if (count > 0) {
            Person[] nonDuplicatePerson = new Person[modes.length + count];

            for (int i = 0; i < modes.length; i++) {
                nonDuplicatePerson[i] = modes[i];
            }
            for (int j = 0; j < count; j++) {
                nonDuplicatePerson[modes.length + j] = newPerson[j];
            }
            if (mode == 103) {
                flightAttendant = nonDuplicatePerson;
            }
            if (mode == 104) {
                passenger = nonDuplicatePerson;
            }
        }


        return result;
    }

    public String deleteFromPersonArr(String instr, int mode) {
        String[] personInfo = instr.split(";");

        Person[] personToChange = new Person[0];

        if (mode == 103)
            personToChange = flightAttendant;
        else if (mode == 104)
            personToChange = passenger;
        String result = "";
        boolean isfound = false;
        if (personToChange.length == 0) {
            for (String id : personInfo) {
                result += "You cannot delete any entity from an EMPTY array.\n";
            }
            return result;
        }


        int count = personToChange.length;

        for (String personToDelete : personInfo) {
            String id = personToDelete.trim();
            isfound = false;

            for (Person newPerson : personToChange) {
                if (newPerson.getEntitiyID().equals(id)) {
                    result += "Successfully Deleted: " + newPerson + ".\n";
                    isfound = true;
                    count--;
                    break;
                }
            }

            if (!isfound) {
                result += "Entity not found : " + id + ".\n";
            }
        }

        Person[] validPerson = new Person[count];
        int i = 0;

        for (Person newPerson : personToChange) {
            boolean shouldRemove = false;

            for (String person : personInfo) {
                if (newPerson.getEntitiyID().equals(person.trim())) {
                    shouldRemove = true;
                    break;
                }
            }

            if (!shouldRemove) {
                validPerson[i++] = newPerson;
            }
        }

        if (mode == 103) {
            flightAttendant = validPerson;
        } else if (mode == 104) {
            passenger = validPerson;
        }

        return result;
    }
     //Method to uptdate passenger charges
    public String updatePersonCharge(String inStr, int mode) {
        String result = "";
        String inputTrim = inStr.trim();
        String[] entries = inputTrim.split(";");
        String ID = " ";
        double charge = 0.0;

        for (int i = 0; i < entries.length; i++) {
            if (passenger.length == 0) {
                result += "You cannot add/update charge using an EMPTY array.\n";
                // System.out.println("You cannot add/update charge using an EMPTY array.");
                continue;
            }

            String[] parts = entries[i].split(",");
            ID = parts[0].trim();
            charge = Double.parseDouble(parts[1].trim());

            boolean isfound = false;

            for (Person isPassenger : passenger) {
                if (ID.equals(isPassenger.getEntitiyID())) {
                    isPassenger.setChargePercent(charge);
                    result += "Successfully Added/Updated: " + isPassenger + ",\n";
                    //  System.out.println("Successfully Added/Updated: " + isPassenger);
                    isfound = true;
                    break;
                }
            }

            if (!isfound) {
                result += "Entity NOT found: " + ID + ".\n";
                // System.out.println("Entity NOT found: " + ID + ".");
            }
        }

        return result;
    }
    //Method to display flight statistics
    public void flightStats() {
        System.out.println(".........................Flight Statistics.........................");
        System.out.println("..........................................................................");
        System.out.printf(".  %-18s: %-38s.%n", "Flight Name", flightName);
        System.out.printf(".  %-18s: %-38s.%n", "Flight Code", flightCode);
        System.out.printf(".  %-18s: %-38s.%n", "Permit", flightPermit);
        System.out.printf(".  %-18s: %-38s.%n", "pilot Name", pilot.toString());

        for (int i = 0; i < flightAttendant.length; i++) {
            System.out.printf(".  %-18s: %-38s.%n", "Flight Attendant " + (i + 1), flightAttendant[i]);
        }

        System.out.printf(".  %-18s: %-35s.%n", "Registered passengers", passenger.length);
        System.out.println(".....................................................................");
    }
     //Method to display charge sheet
    public void chargeSheet() {
        Person[] passengers = getPassenger();

        // Sort passengers by charges(lowest to highest)
        for (int i = 0; i < passengers.length - 1; i++) {
            //j+1 so we can compare passenger at i with every other passengers
            for (int j = i + 1; j < passengers.length; j++) {
                if (passengers[i].getChargePercent() > passengers[j].getChargePercent()) {
                    // Swap
                    Person temp = passengers[i];
                    passengers[i] = passengers[j];
                    passengers[j] = temp;
                }
            }
        }
        System.out.println(".......................Flight Chargesheet........................");
        System.out.printf(". %-4s%-14s%-13s%-20s%-10s.%n", "P/N.", "passenger ID", "SURNAME", "First Name", "Charge");
        System.out.println("................................................................");

        for (int i = 0; i < passengers.length; i++) {
            System.out.printf(". %-4d%-14s%-13s%-20s%-10.2f.%n",
                    (i + 1),
                    passengers[i].getEntitiyID().toUpperCase(),
                    passengers[i].getLastName(),
                    passengers[i].getFirstName(),
                    passengers[i].getChargePercent());
        }
        System.out.println("................................................................");
    }
}



