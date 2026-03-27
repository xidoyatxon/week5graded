public class Flight {

    private String flightID;
    private String destination;
    private BoardingPass boardingPass; // Composition


    public Flight(String flightID, String destination,
                  String seatNumber, String gate) {

        this.flightID = flightID;
        this.destination = destination;

        // IMPORTANT: BoardingPass created INSIDE Flight
        this.boardingPass = new BoardingPass(seatNumber, gate);
    }


    public String toString() {
        return "Flight ID: " + flightID +
                ", Destination: " + destination +
                ", " + boardingPass;
    }
}