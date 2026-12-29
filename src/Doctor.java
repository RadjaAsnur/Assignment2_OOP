public class Doctor extends Person{
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Non-Sprecialization";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization,
                    double salary){
        super(name, age);
        setSpecialization(specialization);
        setSalary(salary);
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.isBlank()) {
            return;
        }
        this.specialization = specialization.trim();
    }

    public double getSalary() {
        return salary;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSalary(double salary) {
        if (salary >= 0 && Double.isFinite(salary)) {
            this.salary = salary;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(salary);
        System.out.println(specialization);
    }

    @Override
    public String toString(){
        return id + " : " + getName() + " "
                + "(" + getAge() +  " Year) " + salary +
                " " + specialization;
    }
}
