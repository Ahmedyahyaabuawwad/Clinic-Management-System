package ClincSystem;

public class Doctor {
private int id;
private String Name;
private String Phone;
private String specialty;
private double consultationRate;

    public Doctor() {
    }

    public Doctor(int id, String Name, String Phone, String specialty, double consultationRate) {
        this.id = id;
        this.Name = Name;
        this.Phone = Phone;
        this.specialty = specialty;
        this.consultationRate = consultationRate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String Phone) {
        this.Phone = Phone;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public double getConsultationRate() {
        return consultationRate;
    }

    public void setConsultationRate(double consultationRate) {
        this.consultationRate = consultationRate;
    }

    @Override
    public String toString() {
        return "Doctor{" + "id=" + id + ", Name=" + Name + ", Phone=" + Phone + ", specialty=" + specialty + ", consultationRate=" + consultationRate + '}';
    }

}
