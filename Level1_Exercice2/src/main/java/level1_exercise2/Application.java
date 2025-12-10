package level1_exercise2;

public class Application {

    @SuppressWarnings("deprecation")
    public void start() {
        FaceToFaceWorker faceToFaceWorker = new FaceToFaceWorker ("Sam", "Green", 13.50);
        OnlineWorker onlineWorker = new OnlineWorker("Bill", "Brown", 15.00);

        System.out.println("The Salary for the face to face worker is: " + faceToFaceWorker.calculateSalary(160));
        System.out.println("The Salary for the online worker is: " + onlineWorker.calculateSalary(160));

        faceToFaceWorker.faceToFaceDeprecatedMethod();
        onlineWorker.onlineDeprecatedMethod();
    }

}
