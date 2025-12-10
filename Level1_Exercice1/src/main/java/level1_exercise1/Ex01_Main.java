package level1_exercise1;

public class Ex01_Main {

    public static void main(String[] args) {

        Worker worker = new Worker ("Mary", "Goodman", 12.00);
        FaceToFaceWorker faceToFaceWorker = new FaceToFaceWorker ("Sam", "Green", 13.50);
        OnlineWorker onlineWorker = new OnlineWorker("Bill", "Brown", 15.00);

        System.out.println("The Salary for the worker is: " + worker.calculateSalary(160));
        System.out.println("The Salary for the face to face worker is: " + faceToFaceWorker.calculateSalary(160));
        System.out.println("The Salary for the online worker is: " + onlineWorker.calculateSalary(160));

    }

}
