//public class Main {
//
//    public static void main(String[] args) {
//
//        // Step 1: Create Flight object
//        Flight flight1 = new Flight(
//                "F604",          // flightID
//                "New York",      // destination
//                "12",           // seatNumber
//                "A1"             // gate
//        );
//
//        // Step 2: Print details
//        System.out.println(flight1);
//
//        // Step 3: Delete flight (for understanding)
//        flight1 = null;
//
//        // BoardingPass also disappears with Flight (Composition)
//        System.out.println("Flight deleted.");
//    }
//}


public class Main {

    public static void main(String[] args) {


        Book book1 = new Book("Physics 1 ", "Somebody");


        Professor prof1 = new Professor("Guiseepine Simone");


        LibrarySystem library = new LibrarySystem();

        library.checkout(prof1, book1);
    }
}