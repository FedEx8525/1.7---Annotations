package level1_exercise2;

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
        double totalSalary;

        totalSalary = this.getCostPorHour() * workedHours;

        return totalSalary;
    }

}
