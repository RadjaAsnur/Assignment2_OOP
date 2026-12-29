public class AppointmentDetails {
    private int date;
    private int time;
    private String room;

    public AppointmentDetails() {
        this.date = 31122000;
        this.time = 0;
        this.room = "rose";
    }

    public AppointmentDetails(int date, int time, String room) {
        setDate(date);
        setTime(time);
        setRoom(room);
    }

    public void setDate(int date) {
        if (date < 0 || date > 31) {
            return;
        }
        this.date = date;
    }

    public void setTime(int time) {
        if (time <= 0) {
            return;
        }
        this.time = time;
    }

    public void setRoom(String room) {
        if (room == null || room.isBlank()) {
            return;
        }
        this.room = room.trim();
    }

    public int getTime() {
        return time;
    }

    public int getDate() {
        return date;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return "Date/Time: " + date + "/" + time + " " +
        "Room: " + room;
    }

}
