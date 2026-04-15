import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

public class SeatLockManager {
    private static SeatLockManager instance;
    
    private final ConcurrentHashMap<String, Lock> lockedSeats = new ConcurrentHashMap<>();
    private final int LOCK_TIMEOUT_SECONDS = 300; 

    private SeatLockManager() {}

    public static synchronized SeatLockManager getInstance() {
        if (instance == null) {
            instance = new SeatLockManager();
        }
        return instance;
    }

    public synchronized boolean lockSeats(List<ShowSeat> seats, String userId) {
        for (ShowSeat seat : seats) {
            if (isSeatLocked(seat)) {
                return false; 
            }
        }
        for (ShowSeat seat : seats) {
            lockSeat(seat, userId);
            seat.setStatus(SeatStatus.LOCKED);
        }
        return true;
    }

    public void unlockSeats(List<ShowSeat> seats) {
        for (ShowSeat seat : seats) {
            lockedSeats.remove(seat.getId());
            seat.setStatus(SeatStatus.AVAILABLE);
        }
    }

    private boolean isSeatLocked(ShowSeat seat) {
        // Changed seat.id to seat.getId()
        if (!lockedSeats.containsKey(seat.getId())) return false;
        Lock lock = lockedSeats.get(seat.getId());
        
        if (Instant.now().getEpochSecond() - lock.lockTime > LOCK_TIMEOUT_SECONDS) {
            lockedSeats.remove(seat.getId());
            return false;
        }
        return true;
    }

    private void lockSeat(ShowSeat seat, String userId) {
        lockedSeats.put(seat.getId(), new Lock(userId, Instant.now().getEpochSecond()));
    }

    private static class Lock {
        String userId;
        long lockTime;
        Lock(String userId, long lockTime) {
            this.userId = userId;
            this.lockTime = lockTime;
        }
    }
}