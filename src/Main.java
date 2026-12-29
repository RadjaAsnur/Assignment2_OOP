import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Person[] people = new Person[50];
        int peopleCount = 0;

        Department cardiology = new Department("Cardiology", 10);

        Doctor d1 = new Doctor("Dr. House", 45, "Diagnostics", 5000);
        Doctor d2 = new Doctor("Dr. Grey", 38, "Surgery", 4500);
        people[peopleCount++] = d1;
        people[peopleCount++] = d2;
        cardiology.addDoctor(d1);
        cardiology.addDoctor(d2);

        Patient p1 = new Patient("Alice", 30, "Checkup", 0);
        people[peopleCount++] = p1;

        Appointment[] appointments = new Appointment[50];
        int appCount = 0;

        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n1. List patients");
            System.out.println("2. List doctors");
            System.out.println("3. Department & doctors");
            System.out.println("4. Appointments");
            System.out.println("5. Book appointment");
            System.out.println("6. Add patient");
            System.out.println("7. Add doctor");
            System.out.println("8. Charge / Pay bill");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            if (!input.hasNextInt()) {
                System.out.println("Input must be int.");
                input.nextLine();
                continue;
            }
            pilih = input.nextInt();
            input.nextLine(); // buang enter

            switch (pilih) {
                case 1:
                    for (int i = 0; i < peopleCount; i++) {
                        if (people[i] instanceof Patient) {
                            System.out.println(people[i]);
                        }
                    }
                    break;

                case 2:
                    for (int i = 0; i < peopleCount; i++) {
                        if (people[i] instanceof Doctor) {
                            System.out.println(people[i]);
                        }
                    }
                    break;

                case 3:
                    cardiology.displayDepartmentInfo();
                    break;

                case 4:
                    if (appCount == 0) {
                        System.out.println("Appointment was empty.");
                    } else {
                        for (int i = 0; i < appCount; i++) {
                            appointments[i].displayAppointment();
                        }
                    }
                    break;

                case 5:
                    System.out.print("Patient ID: ");
                    int pid = input.nextInt();
                    System.out.print("Doctor ID: ");
                    int did = input.nextInt();
                    System.out.print("Date (int): ");
                    int date = input.nextInt();
                    System.out.print("Time (int): ");
                    int time = input.nextInt();
                    input.nextLine();
                    System.out.print("Room: ");
                    String room = input.nextLine();

                    Patient foundP = null;
                    Doctor foundD = null;
                    for (int i = 0; i < peopleCount; i++) {
                        if (people[i] instanceof Patient && people[i].getId() == pid) {
                            foundP = (Patient) people[i];
                        }
                        if (people[i] instanceof Doctor && people[i].getId() == did) {
                            foundD = (Doctor) people[i];
                        }
                    }

                    if (foundP != null && foundD != null && appCount < appointments.length) {
                        appointments[appCount++] = new Appointment(foundP, foundD, date, time, room);
                        System.out.println("Appointment tersimpan.");
                    } else {
                        System.out.println("ID not found or full.");
                    }
                    break;

                case 6:
                    System.out.print("Name: ");
                    String pName = input.nextLine();
                    System.out.print("age: ");
                    int pAge = input.nextInt();
                    input.nextLine();
                    System.out.print("Diagnosis: ");
                    String diag = input.nextLine();
                    System.out.print("OutstandingBalance: ");
                    double bal = input.nextDouble();
                    input.nextLine();

                    if (peopleCount < people.length) {
                        people[peopleCount++] = new Patient(pName, pAge, diag, bal);
                        System.out.println("Patient added.");
                    }
                    break;

                case 7:
                    System.out.print("Name: ");
                    String dName = input.nextLine();
                    System.out.print("Age: ");
                    int dAge = input.nextInt();
                    input.nextLine();
                    System.out.print("Specialization: ");
                    String spec = input.nextLine();
                    System.out.print("Salary: ");
                    double sal = input.nextDouble();
                    input.nextLine();

                    if (peopleCount < people.length) {
                        Doctor baru = new Doctor(dName, dAge, spec, sal);
                        people[peopleCount++] = baru;
                        cardiology.addDoctor(baru);
                        System.out.println("Doctor added.");
                    }
                    break;

                case 8:
                    System.out.print("Patient ID: ");
                    int targetId = input.nextInt();
                    System.out.print("1=Charge, 2=Pay: ");
                    int mode = input.nextInt();
                    System.out.print("Amount: ");
                    double amt = input.nextDouble();
                    input.nextLine();

                    Patient target = null;
                    for (int i = 0; i < peopleCount; i++) {
                        if (people[i] instanceof Patient && people[i].getId() == targetId) {
                            target = (Patient) people[i];
                        }
                    }

                    if (target == null) {
                        System.out.println("Patient not found.");
                    } else if (mode == 1) {
                        System.out.println(target.addCharge(amt) ? "Charge success" : "Ignored");
                    } else if (mode == 2) {
                        System.out.println(target.payBill(amt) ? "Pay Success" : "Ignored");
                    } else {
                        System.out.println("Wrong Choice.");
                    }
                    break;

                case 0:
                    System.out.println("Done.");
                    break;

                default:
                    System.out.println("Menu not exist.");
            }
        }

        input.close();
    }
}