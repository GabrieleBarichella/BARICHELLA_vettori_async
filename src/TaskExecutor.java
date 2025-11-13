import java.util.concurrent.Callable;

public class TaskExecutor implements Callable<Double> {
    private final Integer[] vector_U;
    private Integer[] vector_V = null;

    public TaskExecutor(Integer[] vector_U) {
        this.vector_U = vector_U;
    }

    public TaskExecutor(Integer[] vector_U, Integer[] vector_V) {
        this.vector_U = vector_U;
        this.vector_V = vector_V;
    }

    public Double call() {
        return vector_V == null ? getVectorModulus() : getScalarProduct();
    }

    private Double getScalarProduct() {
        double result = 0.0;
        for(int i = 0; i < vector_U.length; i++) result += vector_U[i] * vector_V[i];
        return result;
    }

    private Double getVectorModulus() {
        double result = 0.0;
        for (Integer integer : vector_U) result += Math.pow(integer, 2);
        return Math.sqrt(result);
    }
}
