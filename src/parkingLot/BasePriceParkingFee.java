package src.parkingLot;

import java.time.Duration;

public class BasePriceParkingFee implements ParkingFee {
    @Override
    public double calculateFee(Ticket ticket) {
        Long secondsParked = Duration.between(ticket.getEntryTime(), ticket.getExitTime()).toSeconds();
        return BASE_FEE * secondsParked;
    }

}
