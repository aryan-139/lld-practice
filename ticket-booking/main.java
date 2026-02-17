import java.io.Console;
import java.util.*;

import entities.seat;
import entities.user;
import enums.SeatStatus;
import service.bookingService;
class TicketBooking{
    public static void main(String[] args){
        //user A, B and try to book same seat at same time
        user userA= new user("Aryan", "U1");
        user userB= new user("Kritika", "U2");
        seat seat1= new seat("S1");
        seat seat2= new seat("S2");

        //seat service 
        bookingService service= new bookingService();
        
        Runnable user1=()->{
           try {
            System.out.println("User 1 booking " + service.bookSeats(List.of(seat1, seat2)));
           } catch (Exception e) {
            e.printStackTrace();
           }
        };
        Runnable user2=()->{
            try {
                System.out.println("User 2 booking " + service.bookSeats(List.of(seat2, seat1)));
            } catch (Exception e) {
               e.printStackTrace(); 
            }
        };
        new Thread(user1).start();
        new Thread(user2).start();


    }
}

/**Flow of control 
 
Building a single city, single theater, ticket booking system. With focus on concurrency and providing a thread safe architecture. 

Functional Requirements: 
1. Movie will have multiple shows 
2. Shows will have seats
3. Book Seat(s)

Non-Functional Requirements: 
1. Seat Locking mechanism
2. Prevent double booking 

Entities: 
1. Seat 
2. Show 
3. 
 */