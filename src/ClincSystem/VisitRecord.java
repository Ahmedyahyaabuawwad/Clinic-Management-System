package ClincSystem;

public class VisitRecord {
private int visitId;
private Appointment appointment;
private String clinicalNotes;
private BillingBreakdown billing;

    public VisitRecord() {
    }

    public VisitRecord(int visitId, Appointment appointment, String clinicalNotes, BillingBreakdown billing) {
        this.visitId = visitId;
        this.appointment = appointment;
        this.clinicalNotes = clinicalNotes;
        this.billing = billing;
    }

    public int getVisitId() {
        return visitId;
    }

    public void setVisitId(int visitId) {
        this.visitId = visitId;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public String getClinicalNotes() {
        return clinicalNotes;
    }

    public void setClinicalNotes(String clinicalNotes) {
        this.clinicalNotes = clinicalNotes;
    }

    public BillingBreakdown getBilling() {
        return billing;
    }

    public void setBilling(BillingBreakdown billing) {
        this.billing = billing;
    }

    @Override
    public String toString() {
        return "VisitRecord{" + "visitId=" + visitId + ", appointment=" + appointment + ", clinicalNotes=" + clinicalNotes + ", billing=" + billing + '}';
    }

}
