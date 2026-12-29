public class Patient extends Person{
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Unspecific";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis,
                   double outstandingBalance) {
        super(name, age);
        setDiagnosis(diagnosis);
        if (Double.isFinite(outstandingBalance) &&
                outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        }
    }


    public boolean addCharge(double amount) {
        if (amount > 0 && Double.isFinite(amount)) {
            outstandingBalance += amount;
            return true;
        }
        return false;
    }

    public boolean payBill(double amount) {
        if(amount > 0 && Double.isFinite(amount) &&
                amount <= outstandingBalance) {
            outstandingBalance -= amount;
            return true;
            }
        return false;
    }


    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis == null || diagnosis.isBlank()) {
            return;
        }
        this.diagnosis = diagnosis;
    }

    private void setOutstandingBalance(double outstandingBalance) {
        if (outstandingBalance >= 0 && Double.isFinite(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("OutstandingBalance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return id + " : " + getName() + " "
                + "(" + getAge() +  " Year) " + diagnosis +
                " " + outstandingBalance;
    }

}
