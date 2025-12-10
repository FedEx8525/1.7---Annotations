package level1_exercise1;

public class FaceToFaceWorker extends Worker {

    private static double costGasoline;

    public FaceToFaceWorker(String name, String surname, double costPorHour) {
        super(name, surname, costPorHour);
        costGasoline = 150;
    }

    public static double getCostGasoline() {
        return FaceToFaceWorker.costGasoline;
    }

    @Override
    public double calculateSalary(int workedHours) {
        double totalSalary;

        totalSalary = super.calculateSalary(workedHours);

        return totalSalary + FaceToFaceWorker.getCostGasoline();
    }

}
