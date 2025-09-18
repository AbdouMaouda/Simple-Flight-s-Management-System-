import org.w3c.dom.ls.LSOutput;

public class Person {

    //Variables
    private String entityID;
    private String firstName;
    private String lastName;
    private double chargePercent;

    //Constructor
    public Person(String entityID, String firstName, String lastName) {
        this.entityID = entityID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.chargePercent = 0;
    }

    public Person() {
        entityID = "";
        firstName = "";
        lastName = "";
        chargePercent = 0;
    }

    public Person(Person objPerson) {
        entityID = objPerson.entityID;
        firstName = objPerson.firstName;
        lastName = objPerson.lastName;
        chargePercent = objPerson.chargePercent;
    }


    //Getter
    public String getEntitiyID() {//Getter 1
        return entityID;
    }

    public String getFirstName() {//Getter 2
        return firstName;
    }

    public String getLastName() {//Getter 3
        return lastName;
    }

    public double getChargePercent() {//Getter 4
        return chargePercent;
    }


    //Setter
    public void setEntitiyID(String entitiyID) {//Setter 1
        this.entityID = entitiyID;
    }

    public void setFirstName(String firstName) {//Setter 2
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setChargePercent(double chargePercent) {
        this.chargePercent = chargePercent;
    }


    //Overload Method()
    public boolean equals(Person anotherPerson) {
        if (anotherPerson.entityID.equals(this.entityID)) {//this.entity is the object
            return true;
        }
        return false;
    }

    //Override Method()
    public String toString() {
        return lastName + "," + firstName + " " + "(" + entityID + ")";
    }

    //Custom method()
    public static String upperCamelCase(String instr) {
        String result = instr.substring(0, 1).toUpperCase() + instr.substring(1);
        return result;

    }

    //Custom Method
    public static String multiUpperCamelCase(String inStr) {
        inStr = inStr.trim();
        int spaceIndex = inStr.indexOf(' ');
        String firstPart = inStr.substring(0, spaceIndex);
        String secondPart = inStr.substring(spaceIndex + 1, spaceIndex + 2).toUpperCase() + inStr.substring(spaceIndex + 2);

        String result = firstPart + " " + secondPart;

        return result;
    }

    public static String upperCase(String inStr) {
        String result = inStr.toUpperCase();
        return result;
    }

    //Method to create the person array
    public static Person[] inStrToPersonArr(String inStr) {
        String[] person = inStr.split(";");
        Person[] NewPerson = new Person[person.length];

        for (int i = 0; i < person.length; i++) {
            String[] personData = person[i].split(",");
            String entityID = personData[0];
            String firstName = personData[1];
            String lastName = personData[2].toUpperCase();
            NewPerson[i] = new Person(entityID, firstName, lastName);

        }

        return NewPerson;
    }
}
