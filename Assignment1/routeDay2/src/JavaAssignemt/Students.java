package JavaAssignemt;

public class Students {
    private String name;
    private int id;
    private float grade1;
    private float grade2;
    private float grade3;

    // use getter & setter with name and id
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // use constractor with grades
    public Students(float grade1, float grade2, float grade3) {
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
    }

    // calculateAverage method
    public float calculateAverage() {
        float avg = (grade1 + grade2 + grade3) / 3;
        return avg;
    }

    // is passed method
    public boolean isPassed() {
        float avg = calculateAverage();
        if (avg >= 50) {
            return true;
        } else {
            return false;
        }
    }

    // display method that show the report of each student
    public void displayInfo(){
     System.out.println ("--- Student Report ---");
     System.out.println ("Name: " + name);
     System.out.println ("ID: " + id);
     System.out.println("Average: " + String.format("%.2f", calculateAverage()));
     System.out.println("Result: " + (isPassed() ? "Passed" : "Failed"));
     System.out.println("---------------------------");
    }


}

