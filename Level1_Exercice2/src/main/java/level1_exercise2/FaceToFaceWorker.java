package level1_exercise2;

public class FaceToFaceWorker extends Worker{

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

        totalSalary = (super.getCostPorHour() * workedHours) + FaceToFaceWorker.getCostGasoline();

        return totalSalary;
    }

    @Deprecated
    void faceToFaceDeprecatedMethod() {
        System.out.println("This is a face to face worker deprecated method.");
    }

}
