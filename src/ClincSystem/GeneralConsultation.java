package ClincSystem;

public class GeneralConsultation extends Appointment {

    public GeneralConsultation() {
    }

    public GeneralConsultation(int appointmentId, Patient patient, Doctor doctor, String dateTime, String status) {
        super(appointmentId, patient, doctor, dateTime, status);
    }

    @Override
    public double calculateFee() {
        return super.calculateFee();
    }

}
