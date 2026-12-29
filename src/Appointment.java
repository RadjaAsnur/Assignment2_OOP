public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;
    private String status;

    public Appointment(Patient patient, Doctor doctor, int date,
                       int time, String room) {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Patient and Doctor must not be null!!!");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails();
        this.details.setRoom(room);
        this.details.setDate(date);
        this.details.setTime(time);
        this.status = "Scheduled";
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getRoom() {
        return details.getRoom();
    }

    public int getDate() {
        return details.getDate();
    }

    public int getTime() {
        return details.getTime();
    }

    public String getStatus() {
        return status;
    }

    public void reschedule(int date, int time, String room) {
        details.setDate(date);
        details.setTime(time);
        details.setRoom(room);
    }

    public void cancel() {
        this.status = "Canceled";
    }

    public void displayAppointment() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Appointment [" + status + "] | Patient: " + patient.getName()
                + " | Doctor: " + doctor.getName()
                + " | " + details;
    }
}
