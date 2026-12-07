public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;
    private int consultationFee;

    public Patient(int patientId, String name, int age, String disease, int consultationFee) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.consultationFee = consultationFee;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 50) {
            this.age = age;
        }
        else {
            System.out.println("Invalid Age");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public int getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(int consultationFee) {
        if (consultationFee > 0) {
            this.consultationFee = consultationFee;
        }
        else {
            System.out.println("Invalid Consultation Fee");
        }
    }

    public void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Consultation Fee: " + consultationFee);
    }

    public static void main(String[] args) {
        Patient p1 = new Patient(1, "Komala", 19, "Fever", 340);

        p1.display();

        p1.setAge(20);
        p1.setConsultationFee(500);

        System.out.println("\nAfter Updating Details:");
        p1.display();
    }
}