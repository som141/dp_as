package domain;

public class Booking {
    private Long reservationId;
    private int period;
    private RoomType roomType;
    private Tier tier;
    private Season season;
    public Booking(Long reservationId, int period, RoomType roomType, Tier tier, Season season) {
        this.reservationId = reservationId;
        this.period = period;
        this.roomType = roomType;
        this.tier = tier;
        this.season = season;
    }
    public Long getReservationId() {
        return reservationId;
    }
    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }
    public int getPeriod() {
        return period;
    }
    public void setPeriod(int period) {
        this.period = period;
    }
    public RoomType getRoomType() {
        return roomType;
    }
    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }
    public Tier getTier() {
        return tier;
    }
    public void setTier(Tier tier) {
        this.tier = tier;
    }
    public Season getSeason() {
        return season;
    }
    public void setSeason(Season season) {
        this.season = season;
    }
    public String toString() {
        return "Booking [reservationId=" + reservationId + ", period=" + period + ", roomType="
                + roomType + ", tier=" + tier + ", season=" + season + "]";
    }


}
