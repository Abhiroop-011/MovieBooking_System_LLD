public class ShowSeat {
    private String id;
    private Show show;
    private Seat seat;
    private SeatType seatType;
    private SeatStatus status;
    private double basePrice;

    public ShowSeat(String id, Show show, Seat seat, SeatType type, double basePrice) {
        this.id = id;
        this.show = show;
        this.seat = seat;
        this.seatType = type;
        this.basePrice = basePrice;
        this.status = SeatStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
}