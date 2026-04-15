import java.util.*;
import java.util.stream.Collectors;

public class MovieBookingSystem {
    // In-memory databases
    private List<City> cities = new ArrayList<>();
    private List<Theatre> theatres = new ArrayList<>();
    private List<Movie> movies = new ArrayList<>();
    private List<Show> shows = new ArrayList<>();
    private List<ShowSeat> showSeats = new ArrayList<>();
    
    private PricingStrategy pricingStrategy;

    public MovieBookingSystem(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public List<Movie> getMoviesInCity(String cityId) {
        return movies; 
    }

    public List<Theatre> getTheatresInCity(String cityId) {
        return theatres.stream()
                .filter(t -> t.getCityId().equals(cityId))
                .collect(Collectors.toList());
    }

    public List<Show> getShowsForMovie(String movieId) {
        return shows.stream()
                .filter(s -> s.getMovie().getId().equals(movieId))
                .collect(Collectors.toList());
    }

    public List<ShowSeat> getSeatsForShow(String showId) {
        return showSeats.stream()
                .filter(ss -> ss.getShow().getId().equals(showId))
                .collect(Collectors.toList());
    }

    public synchronized String bookTickets(String userId, String showId, List<ShowSeat> selectedSeats, PaymentStrategy paymentMode) {
        SeatLockManager lockManager = SeatLockManager.getInstance();
        
        if (!lockManager.lockSeats(selectedSeats, userId)) {
            throw new RuntimeException("One or more seats are already booked or locked. Please select different seats.");
        }

        try {
            double totalAmount = 0;
            for (ShowSeat seat : selectedSeats) {
                totalAmount += pricingStrategy.calculatePrice(seat, seat.getShow());
            }

            boolean paymentSuccess = paymentMode.processPayment(totalAmount);

            if (paymentSuccess) {
                for (ShowSeat seat : selectedSeats) {
                    seat.setStatus(SeatStatus.BOOKED);
                }
                return "Booking Confirmed! Total: Rs. " + totalAmount;
            } else {
                throw new RuntimeException("Payment Failed.");
            }
        } catch (Exception e) {
            lockManager.unlockSeats(selectedSeats);
            throw e;
        }
    }

    public void cancelBooking(List<ShowSeat> bookedSeats) {
        for (ShowSeat seat : bookedSeats) {
            seat.setStatus(SeatStatus.AVAILABLE);
        }
        SeatLockManager.getInstance().unlockSeats(bookedSeats);
        System.out.println("Booking Cancelled. Seats released.");
    }

    public void addMovie(Movie movie) { movies.add(movie); }
    public void addTheatre(Theatre theatre) { theatres.add(theatre); }

    public void addShow(Show show) { shows.add(show); }
    public void deleteShow(Show show) { shows.remove(show); }
    
    public void updatePricingRules(PricingStrategy newStrategy) {
        this.pricingStrategy = newStrategy;
    }
}