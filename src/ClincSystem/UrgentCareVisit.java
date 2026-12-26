package ClincSystem;

public class UrgentCareVisit extends Appointment {

    private double additionalFee;

    public UrgentCareVisit() {
    }


    public UrgentCareVisit(double additionalFee, int appointmentId, Patient patient, Doctor doctor, String dateTime, String status) {
        super(appointmentId, patient, doctor, dateTime, status);
        this.additionalFee = additionalFee;
    }

    @Override
    public double calculateFee() {
        return super.calculateFee() + additionalFee;
    }

    public double getAdditionalFee() {
        return additionalFee;
    }

    public void setAdditionalFee(double additionalFee) {
        this.additionalFee = additionalFee;
    }

    @Override
    public String toString() {
        return super.toString() + ", additionalFee=" + additionalFee;
    }

}
