package ClincSystem;

public class Patient {
private int id;
private String Name;
private String Phone;
private int age;

    public Patient() {
    }

    public Patient(int id, String Name, String Phone, int age) {
        this.id = id;
        this.Name = Name;
        this.Phone = Phone;
        this.age = age;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Patient{" + "id=" + id + ", Name=" + Name + ", Phone=" + Phone + ", age=" + age + '}';
    }

}
