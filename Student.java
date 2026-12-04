public class Student {

    String usn;
    String name;
    int javaMarks;
    int mathsMarks;
    int physicsMarks;

    // Constructor
    Student(String usn, String name,
            int javaMarks, int mathsMarks, int physicsMarks) {

        this.usn = usn;
        this.name = name;
        this.javaMarks = javaMarks;
        this.mathsMarks = mathsMarks;
        this.physicsMarks = physicsMarks;
    }

    // Display student details
    void displayDetails() {

        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Java Marks: " + javaMarks);
        System.out.println("Maths Marks: " + mathsMarks);
        System.out.println("Physics Marks: " + physicsMarks);
    }

    // Calculate total marks
    int calculateTotal() {

        return javaMarks + mathsMarks + physicsMarks;
    }

    // Calculate average
    double calculateAverage() {

        return calculateTotal() / 3.0;
    }

    // Calculate result
    String calculateResult() {

        double average = calculateAverage();

        if (average >= 85) {
            return "Excellent";
        }
        else if (average >= 60) {
            return "First Class";
        }
        else if (average >= 35) {
            return "Pass";
        }
        else {
            return "Fail";
        }
    }
}
