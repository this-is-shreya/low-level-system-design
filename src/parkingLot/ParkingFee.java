package src.parkingLot;

public interface ParkingFee {
    static final double BASE_FEE = 10.0;
    double calculateFee(Ticket ticket);
}
