public class Department {
    private String name;
    private final Doctor[] doctors;
    private int doctorCount;

    public Department(String name, int capacity) {
        setName(name);
        int safeCapacity = Math.max(1, capacity);
        this.doctors = new Doctor[safeCapacity];
        this.doctorCount = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            return;
        }
        this.name = name;
    }

    public Boolean addDoctor(Doctor doctor) {
        if (doctor == null || doctorCount >= doctors.length) {
            return false;
        }

        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i] == doctor ||
                    doctors[i].getId() == doctor.getId()) {
                return false;
            }
        }
        doctors[doctorCount++] = doctor;
        return true;
    }

    public Doctor[] getDoctors() {
        Doctor[] active = new Doctor[doctorCount];
        for (int i = 0; i < doctorCount; i++) {
            active[i] = doctors[i];
        }
        return active;
    }

    public  void displayDepartmentInfo() {
        System.out.println("Department: " + name + " " +
                doctorCount + " doctors");
        for (int i = 0; i < doctorCount; i++) {
            System.out.println(" -" + doctors[i]);
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name + "', doctors=" +
                doctorCount + "/" + doctors.length + "}";
    }
}
