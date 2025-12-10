package level1_exercise1;

public class OnlineWorker extends Worker {

    private static final double INTERNET_FLAT = 39.99;

    public OnlineWorker(String name, String surname, double costPorHour) {
        super(name, surname, costPorHour);
    }

    private double getINTERNET_FLAT() {
        return INTERNET_FLAT;
    }

    @Override
    public double calculateSalary(int workedHours) {
        double totalSalary;

        totalSalary = super.calculateSalary(workedHours);

        return totalSalary + this.getINTERNET_FLAT()  ;
    }
}
