package src.parkingLot;

public class ParkingLotManager {
    
    public static void main(String[] args) {
        
        // ParkingFee parkingFee = new BasePriceParkingFee();
        ParkingFee parkingFee = new PeakHourParkingFee();
        
        ParkingLot parkingLot = new ParkingLot();

        // create parking spot for car, bus and motorcycle
        ParkingSpot carSpot1 = new ParkingSpot(1, VehicleType.CAR);
        ParkingSpot busSpot1 = new ParkingSpot(2, VehicleType.BUS);
        ParkingSpot motorcycleSpot1 = new ParkingSpot(3, VehicleType.MOTORCYCLE);

        parkingLot.addParkingSpot(VehicleType.CAR, carSpot1);
        parkingLot.addParkingSpot(VehicleType.BUS, busSpot1);
        parkingLot.addParkingSpot(VehicleType.MOTORCYCLE, motorcycleSpot1);

        // park a car
        Vehicle car = new Vehicle("ABC123", VehicleType.CAR);
        Ticket carTicket = parkingLot.parkVehicle(car);

        // park another car
        // Vehicle car2 = new Vehicle("XYZ789", VehicleType.CAR);
        // Ticket car2Ticket = parkingLot.parkVehicle(car2);

        // unpark the first car
        parkingLot.unparkVehicle(carTicket);

        // calculate and print parking fee for the first car
        double fee = parkingFee.calculateFee(carTicket);
        System.out.println("Parking fee for car: " + fee);
    }
}
