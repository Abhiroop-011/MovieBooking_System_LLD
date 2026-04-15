import java.util.ArrayList;
import java.util.List;

public class Screen {
    private String id;
    private String name;
    private ScreenType screenType;
    private List<Seat> physicalSeats;

    public Screen(String id, String name, ScreenType screenType) {
        this.id = id;
        this.name = name;
        this.screenType = screenType;
        this.physicalSeats = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public void setScreenType(ScreenType screenType) {
        this.screenType = screenType;
    }

    public List<Seat> getPhysicalSeats() {
        return physicalSeats;
    }

    public void addSeat(Seat seat) {
        this.physicalSeats.add(seat);
    }
}