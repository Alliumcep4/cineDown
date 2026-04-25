package com.daw.cinemadaw.config;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.daw.cinemadaw.domain.cinema.Cinema;
import com.daw.cinemadaw.domain.cinema.Room;
import com.daw.cinemadaw.domain.cinema.Seat;
import com.daw.cinemadaw.domain.cinema.SeatType;
import com.daw.cinemadaw.domain.user.Role;
import com.daw.cinemadaw.domain.user.User;
import com.daw.cinemadaw.repository.CinemaRepository;
import com.daw.cinemadaw.repository.RoomRepository;
import com.daw.cinemadaw.repository.SeatRepository;
import com.daw.cinemadaw.repository.UserRepository;

import jakarta.transaction.Transactional;

@Component
public class Proves implements CommandLineRunner{

    private CinemaRepository cinemaRepository; 
    private RoomRepository roomRepository; 
    private SeatRepository seatRepository; 
    private UserRepository userRepository; 
    BCryptPasswordEncoder encoder; 


    public Proves(CinemaRepository cinemaRepository, RoomRepository roomRepository, SeatRepository seatRepository,
            UserRepository userRepository, BCryptPasswordEncoder encoder) {
        this.cinemaRepository = cinemaRepository;
        this.roomRepository = roomRepository;
        this.seatRepository = seatRepository;
        this.userRepository = userRepository;
        this.encoder = encoder;
    }


    @Transactional
    @Override

    public void run(String... args) throws Exception {
        User admin = new User(); 
        admin.setUsername("admin");
        admin.setPassword(encoder.encode("1234")); 
        admin.setRole(Role.ADMIN);
        userRepository.save(admin);

        User client = new User(); 
        client.setUsername("client");
        client.setPassword(encoder.encode("1234")); 
        client.setRole(Role.CLIENT);
        userRepository.save(client);

    
        Cinema cinema1 = new Cinema("Meyers", "Oscar Mayer", "Bridgeport", "43130");
        cinemaRepository.save(cinema1);
        
        Cinema cinema3D = new Cinema("Popsicle", "Wolf Street", "Cheep cheep beach", "45120");
        cinemaRepository.save(cinema3D);

          cinema3D.getRooms();
         Room room3D1 = new Room(178, "Sala 3D1"); 
         room3D1.setCinema(cinema3D);
         cinema3D.getRooms().add(room3D1);
         cinemaRepository.save(cinema3D);




         Room room1 = new Room(50, "Fart hall");
         room1.setCinema(cinema1);
         roomRepository.save(room1);

         Room room2 = new Room(60, "Floss hall");
         room2.setCinema(cinema1);
         roomRepository.save(room2);

         Room room3 = new Room(80, "Moss hall");
         room3.setCinema(cinema1);
         roomRepository.save(room3);

         Room room4 = new Room(100, "Sugar hall");
         room4.setCinema(cinema3D);
         roomRepository.save(room4);

         Room room5 = new Room(42, "Salt hall");
         room5.setCinema(cinema3D);
         roomRepository.save(room5);

         System.out.println(room3.getCinema().getName());

         Optional<Cinema> optionalCinema = cinemaRepository.findById(1L);
         if (optionalCinema.isPresent()) {
            Cinema cinema = optionalCinema.get();
            System.out.println(cinema);
            List<Room> rooms = cinema.getRooms();
            for(Room room: rooms) {
                System.out.println(room);
            }
         } else {
            System.out.println("Error, not found");
         }

         List<Room> llista = roomRepository.findAll();
         for (Room room : llista) {
            System.out.println(room);

            for (int i = 0; i <10; i++) {
                for (int j = 0; j < 10; j++) {
                    Seat seat = new Seat(i + "", j, i, j, SeatType.STANDARD, true);
                    seat.setRoom(room);
                    seatRepository.save(seat);
                }
            }

         }
         Optional<Cinema> optionalC = cinemaRepository.findById(1L);
         if(optionalC.isPresent()) {
            Cinema c = optionalC.get(); 
            System.out.println(c);
            List<Room> sales = c.getRooms(); 
            for(Room r : sales) {
                System.out.println(r);
                List <Seat> seients = r.getSeats();
                for (Seat s : seients) {
                    System.out.println(s);
                }

            }

        
         }

       


    }
}
        

         /* 
         
            */

         /* 
  List<Seat> allSeats = new ArrayList<>();
    for (Room room : roomRepository.findAll()) {
        for (int i = 0; i < 10; i++) { 
            char rowChar = (char) ('A' + i);
            for (int j = 1; j <= 10; j++) { 
                Seat seat = new Seat("Fila " + rowChar, j, j, 1, SeatType.STANDARD, true);
                seat.setRoom(room);
                allSeats.add(seat);
            }
        }
    }
            seatRepository.saveAll(allSeats);

        */


 
      /* List<Cinema> llista = cinemaRepository.findAll(); 
        for (Cinema cinema : llista) {
            System.out.println(cinema);
        }

        System.out.println(cinema1);
        cinema1.setCity("Bridgeport");
        cinemaRepository.save(cinema1);

        List<Cinema> llista2 = cinemaRepository.findByCity("Hidden Springs");
        for (Cinema cinema : llista2) {
            System.out.println(cinema);
        }
    }
         */
    