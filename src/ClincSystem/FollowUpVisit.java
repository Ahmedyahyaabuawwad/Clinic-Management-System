package ClincSystem;

public class FollowUpVisit extends Appointment{
private double discount; 

    public FollowUpVisit() {
    }


    public FollowUpVisit(double discount, int appointmentId, Patient patient, Doctor doctor, String dateTime, String status) {
        super(appointmentId, patient, doctor, dateTime, status);
        this.discount = discount;
    }

    @Override
    public double calculateFee() {
        return Math.max(0, super.calculateFee() - discount);
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public String toString() {
        return super.toString() + ", discount=" + discount;
    }

}
