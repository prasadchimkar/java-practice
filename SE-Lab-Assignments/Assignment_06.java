abstract class Transport {

    double distance;
    String travel_class;

    Transport(double distance, String travel_class) {
        this.distance = distance;
        this.travel_class = travel_class;
    }

    abstract double calculate_fare();
}

class Bus extends Transport {

    Bus(double distance, String travel_class) {
        super(distance, travel_class);
    }

    double calculate_fare() {

        System.out.println("Select travel class (AC, Non AC):");

        if (travel_class.equalsIgnoreCase("AC")) {
            return distance * 6.0;
        } 
        else {
            return distance * 4.0;
        }
    }
}

class Train extends Transport {

    Train(double distance, String travel_class) {
        super(distance, travel_class);
    }

    double calculate_fare() {

        System.out.println(
            "Select travel class (AC, Non AC, Sleeper):"
        );

        if (travel_class.equalsIgnoreCase("AC")) {
            return distance * 8.0;
        } 
        else if (travel_class.equalsIgnoreCase("Non AC")) {
            return distance * 5.0;
        } 
        else {
            return distance * 6.0;
        }
    }
}

class Flight extends Transport {

    Flight(double distance, String travel_class) {
        super(distance, travel_class);
    }

    double calculate_fare() {

        System.out.println(
            "Select travel class (Business, First class, Economy):"
        );

        if (travel_class.equalsIgnoreCase("Business")) {
            return distance * 12.0;
        } 
        else if (travel_class.equalsIgnoreCase("First class")) {
            return distance * 10.0;
        } 
        else {
            return distance * 8.0;
        }
    }
}

class Sample_transport {

    public static void main(String[] args) {

        Transport[] Bookings = {
            new Bus(150, "Non AC"),
            new Train(300, "AC"),
            new Flight(600, "Economy")
        };

        System.out.println("===== Fare Details =====");

        for (Transport t : Bookings) {

            System.out.println(
                t.getClass().getSimpleName()
                + " (" + t.travel_class + ") Fare = RS."
                + t.calculate_fare()
            );
        }
    }
}