package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;

import entities.seat;
import enums.SeatStatus;

public class bookingService {
    public boolean bookSeats(List<seat> seats) throws InterruptedException {
        List<seat> modifiableSeats = new ArrayList<>(seats);
        //sort the received seats to avoid deadlock conditions 
        modifiableSeats.sort(Comparator.comparing(seat::getSeatId));
        List<seat> lockedSeats= new ArrayList<>();
        
        try {
            //acquire locks for all the seats 
            for(seat seat: seats){
                boolean locked= seat.getLock().tryLock(500, TimeUnit.MILLISECONDS);

                if(!locked){
                    return false; 
                }
                lockedSeats.add(seat);
            }
            //check availability of all seats 
            for(seat seat: seats){
                if(seat.getStatus()==SeatStatus.BOOKED)
                return false; 
            }

            //book seats atomically 
            for(seat seat: seats){
                seat.book();
            }

            return true;
            
        } finally{
            //unlock all the seats
            for(seat seat: lockedSeats){
                seat.getLock().unlock();
            }
        }
    }
}
