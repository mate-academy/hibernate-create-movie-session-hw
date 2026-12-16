package mate.academy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import mate.academy.lib.Injector;
import mate.academy.model.CinemaHall;
import mate.academy.model.Movie;
import mate.academy.model.MovieSession;
import mate.academy.service.CinemaHallService;
import mate.academy.service.MovieService;
import mate.academy.service.MovieSessionService;

public class Main {
    public static void main(String[] args) {

        Movie matrix = new Movie();
        matrix.setTitle("Matrix");
        matrix.setDescription("science fiction");
        Movie fastAndFurious = new Movie();
        fastAndFurious.setTitle("Fast and Furious");
        fastAndFurious.setDescription("action movie");
        Injector injector = Injector.getInstance("mate.academy");
        MovieService movieService =
                (MovieService) injector.getInstance(MovieService.class);
        movieService.add(matrix);
        movieService.add(fastAndFurious);

        System.out.println(movieService.get(1L));
        System.out.println(movieService.getAll());

        CinemaHallService cinemaHallService =
                (CinemaHallService) injector.getInstance(CinemaHallService.class);

        CinemaHall firstCinemaHall = new CinemaHall();
        firstCinemaHall.setCapacity(100);
        firstCinemaHall.setDescription("Small hall");
        cinemaHallService.add(firstCinemaHall);

        CinemaHall secondCinemaHall = new CinemaHall();
        secondCinemaHall.setCapacity(200);
        secondCinemaHall.setDescription("Average hall");
        cinemaHallService.add(secondCinemaHall);

        CinemaHall thirdCinemaHall = new CinemaHall();
        thirdCinemaHall.setCapacity(300);
        thirdCinemaHall.setDescription("Large hall");
        cinemaHallService.add(thirdCinemaHall);

        System.out.println(cinemaHallService.get(1L));
        System.out.println(cinemaHallService.getAll());

        MovieSession firstMovieSession = new MovieSession();
        firstMovieSession.setShowTime(LocalDateTime.now());
        firstMovieSession.setMovie(matrix);
        firstMovieSession.setCinemaHall(firstCinemaHall);
        MovieSessionService movieSessionService =
                (MovieSessionService) injector.getInstance(MovieSessionService.class);
        movieSessionService.add(firstMovieSession);

        MovieSession secondMovieSession = new MovieSession();
        secondMovieSession.setShowTime(LocalDateTime.now());
        secondMovieSession.setMovie(fastAndFurious);
        secondMovieSession.setCinemaHall(secondCinemaHall);
        movieSessionService.add(secondMovieSession);

        System.out.println(movieSessionService.get(1L));
        System.out.println(movieSessionService.findAvailableSessions(1L, LocalDate.now()));
    }
}
