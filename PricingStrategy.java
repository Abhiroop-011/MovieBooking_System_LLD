public interface PricingStrategy {
    double calculatePrice(ShowSeat seat, Show show);
}