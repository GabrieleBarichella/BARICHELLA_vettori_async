import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {
        int dimension = getDimension();
        Integer[] U = getRandomVector(dimension);
        Integer[] V = getRandomVector(dimension);

        System.out.println("Generated Vector U: " + getStringVector(U));
        System.out.println("Generated Vector V: " + getStringVector(V));

        ExecutorService executor = Executors.newFixedThreadPool(3);
        Future<Double> scalar_product = executor.submit(new TaskExecutor(U, V));
        Future<Double> U_vector_modulus = executor.submit(new TaskExecutor(U));
        Future<Double> V_vector_modulus = executor.submit(new TaskExecutor(V));

        double result = (scalar_product.get() / (U_vector_modulus.get() * V_vector_modulus.get()));

        System.out.println("The angle between the two vectors is: " + String.format("%.3f", Math.acos(result)));

        executor.shutdown();
    }

    private static int getDimension() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insert vectors dimension (values will be inserted randomly): ");
        int result = sc.nextInt(); sc.nextLine();
        return result;
    }

    private static Integer[] getRandomVector(int dimension) {
        Integer[] result = new Integer[dimension];
        for(int i = 0; i < dimension; i++)
            result[i] = new Random().nextInt(10);
        return result;
    }

    private static String getStringVector(Integer[] vector) {
        StringBuilder message = new StringBuilder();
        for (Integer integer : vector) message.append(integer).append(" ");
        return message.toString();
    }
}


