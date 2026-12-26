package ClincSystem;

import java.util.ArrayList;

public class ClinicSystem {

    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();
    private ArrayList<VisitRecord> visits = new ArrayList<>();

    public void registerPatient(Patient patient) {
        patients.add(patient);
    }

    public void registerDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public boolean bookAppointment(Appointment a) {
        if (hasConflict(a)) {
            return false;
        }

        a.setStatus("Booked");
        appointments.add(a);
        return true;
    }

    public void cancelAppointment(int id) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId() == id) {
                a.cancel();
                return;
            }
        }

        System.out.println("Appointment not found.");
    }

    public boolean rescheduleAppointment(int id, String time) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId() == id) {

                if (!"Booked".equals(a.getStatus())) {
                    return false;
                }

                String oldTime = a.getDateTime();
                a.setDateTime(time);

                if (hasConflict(a)) {
                    a.setDateTime(oldTime);
                    return false;
                }

                return true;
            }
        }

        return false;
    }

    public boolean hasConflict(Appointment a) {
        for (Appointment ap : appointments) {
            if (ap != a
                    && "Booked".equals(ap.getStatus())
                    && ap.getDateTime().equals(a.getDateTime())
                    && (ap.getDoctor().getId() == a.getDoctor().getId()
                    || ap.getPatient().getId() == a.getPatient().getId())) {

                return true;
            }
        }

        return false;
    }

    public void completeVisit(int id, String notes) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId() == id
                    && "Booked".equals(a.getStatus())) {

                double baseFee = a.getDoctor().getConsultationRate();
                double additionalFee = 0;
                double discount = 0;

                if (a instanceof UrgentCareVisit) {
                    UrgentCareVisit u = (UrgentCareVisit) a;
                    additionalFee = u.getAdditionalFee();

                } else if (a instanceof FollowUpVisit) {
                    FollowUpVisit f = (FollowUpVisit) a;
                    discount = f.getDiscount();
                }

                BillingBreakdown billing = new BillingBreakdown(
                        baseFee, additionalFee, discount);

                VisitRecord visit = new VisitRecord(
                        visits.size() + 1, a, notes, billing);

                a.setStatus("Completed");
                visits.add(visit);
                return;
            }
        }

        System.out.println("Cannot complete appointment.");
    }

    public void viewSchedule() {
        System.out.println("====== CLINIC SCHEDULE ======");
        for (Appointment a : appointments) {
            if ("Booked".equals(a.getStatus())) {
                System.out.println("------------------------------");
                System.out.println("Appointment ID : " + a.getAppointmentId());
                System.out.println("Patient Name   : " + a.getPatient().getName());
                System.out.println("Doctor Name    : " + a.getDoctor().getName());
                System.out.println("Specialty      : " + a.getDoctor().getSpecialty());
                System.out.println("Date & Time    : " + a.getDateTime());
                System.out.println("Fee            : " + a.calculateFee() + " JD");
                System.out.println("Status         : " + a.getStatus());
                System.out.println("------------------------------");
            }
        }
    }

    public void viewPatientHistory(int id) {
        System.out.println("====== PATIENT HISTORY ======");
        for (VisitRecord v : visits) {
            if (v.getAppointment().getPatient().getId() == id) {
                System.out.println("------------------------------");
                System.out.println("Visit ID       : " + v.getVisitId());
                System.out.println("Patient Name   : " + v.getAppointment().getPatient().getName());
                System.out.println("Doctor Name    : " + v.getAppointment().getDoctor().getName());
                System.out.println("Date & Time    : " + v.getAppointment().getDateTime());
                System.out.println("Clinical Notes : " + v.getClinicalNotes());
                System.out.println("Base Fee       : " + v.getBilling().getBaseFee() + " JD");
                System.out.println("Additional Fee : " + v.getBilling().getAdditionalFee() + " JD");
                System.out.println("Discount       : " + v.getBilling().getDiscount() + " JD");
                System.out.println("Total Fee      : " + v.getBilling().calculateTotal() + " JD");
                System.out.println("------------------------------");
            }
        }
    }
}
