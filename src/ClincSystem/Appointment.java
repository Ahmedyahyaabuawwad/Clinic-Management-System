package ClincSystem;

public class Appointment {

    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String dateTime;
    private String status;

    public Appointment() {
    }

    public Appointment(int appointmentId, Patient patient, Doctor doctor, String dateTime, String status) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.status = status;
    }

    public double calculateFee() {
        if (doctor == null) {
            throw new IllegalStateException("No doctor assigned.");
        }
        return doctor.getConsultationRate();
    }

    public void cancel() {
        if ("Completed".equals(status)) {
            System.out.println("Cannot cancel a completed appointment.");
        } else {
            this.status = "Cancelled";
        }
    }

    public void reschedule(String dateTime) {
        if ("Booked".equals(status)) {
            this.dateTime = dateTime;
        } else {
            System.out.println("Cannot reschedule this appointment.");
        }
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Appointment{" + "appointmentId=" + appointmentId + ", patient=" + patient + ", doctor=" + doctor + ", dateTime=" + dateTime + ", status=" + status + '}';
    }

}
