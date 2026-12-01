public class Passengers {
    private final int passengerId;
    private final String name;     //Fields are final so passenger info does not change after creation.
    private final String flightNumber;      // We define Passengers class attributes in this part
    private final String ticketClass;       //passengerId,name,flightNumber,ticketClass,boardingGroup
    private final int boardingGroup;

    public Passengers(int passengerId, String name, String flightNumber,
                     String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;     //We assıgns passengerId,name,flightNumber,ticketClass,boardingGroup
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }
    public int Passenger_Id() {   //Returns the PassengerId
        return passengerId;
    }
    public String Name_() {     //Returns the name
        return name;
    }

    public String Flight_Number() {   // Returns the FlightNumber
        return flightNumber;
    }

    public String Ticket_Class() {    // Returns the TicketClass
        return ticketClass;
    }

    public int Boarding_Group() {    //Returns the Boarding Group
        return boardingGroup;
    }

   public void passengerInfo(){  // This prints ınformations about passengers
       System.out.println("Passenger Id="+passengerId);
       System.out.println("Name="+name);
       System.out.println("Flight Number="+flightNumber);
       System.out.println("Ticket Class="+ticketClass);
       System.out.println("Boarding Group="+ boardingGroup);
    }
}
