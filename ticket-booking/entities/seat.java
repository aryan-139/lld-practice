package entities;
import java.util.concurrent.locks.ReentrantLock;

import enums.SeatStatus;

public class seat {
    private final String seatId; 
    private SeatStatus status;
    private final ReentrantLock lock;

    public seat(String seatId){
        this.seatId = seatId;
        this.status = SeatStatus.AVAILABLE;
        this.lock= new ReentrantLock();
    }

    public String getSeatId(){
        return seatId;
    }

    //book a seat
    public void book(){
        this.status=SeatStatus.BOOKED;
    }

    //get status 
    public SeatStatus getStatus(){
        return this.status;
    }

    //get lock 
    public ReentrantLock getLock(){
        return lock;
    }    
}
