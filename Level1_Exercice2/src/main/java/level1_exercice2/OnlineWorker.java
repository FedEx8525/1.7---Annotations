package level1_exercice2;

public class OnlineWorker extends Worker{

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

        totalSalary = (this.getCostPorHour() * workedHours) + this.getINTERNET_FLAT();

        return totalSalary;
    }

    @Deprecated
    void onlineDeprecatedMethod() {
        System.out.println("This is a online worker deprecated method!");
    }

}
