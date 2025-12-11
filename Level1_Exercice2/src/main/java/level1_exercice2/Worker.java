package level1_exercice2;

public class Worker {

    private String name;
    private String surname;
    private double costPorHour;

    public Worker (String name, String surname, double costPorHour) {

        this.name = name;
        this.surname = surname;
        this.costPorHour = costPorHour;
    }

    public String getName(){
        return this.name;
    }
    public String getSurname() {
        return this.surname;
    }
    public double getCostPorHour() {
        return this.costPorHour;
    }

    public double calculateSalary(int workedHours) {

        if(workedHours < 0) {
            throw new IllegalArgumentException("Error: you cannot put negativ huors.");
        }

        double totalSalary = this.getCostPorHour() * workedHours;

        return totalSalary;
    }

}
