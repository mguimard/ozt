package demo.threads;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;


// RecursiveTask<T> == Callable<T> qui peut forker
// RecurstiveAction == Runnable qui peut forker

class LongRunningTask extends RecursiveTask<Integer> {
	private static final long serialVersionUID = 1L;

	@Override
	protected Integer compute() {
		
		return 0;
	}
}

public class Recurs {
	 public static void main(String[] args) {

	        int[] numbers = new int[100_000_000];

	        // Initialize array
	        for (int i = 0; i < numbers.length; i++) {
	            numbers[i] = 1;
	        }

	        ForkJoinPool pool = new ForkJoinPool();

	        long result = pool.invoke(
	            new ArraySumTask(numbers, 0, numbers.length)
	        );

	        System.out.println("Sum = " + result);

	        pool.shutdown();
	    }
}


class ArraySumTask extends RecursiveTask<Long> {

    private static final int THRESHOLD = 10_000_000;

    private final int[] array;
    private final int start;
    private final int end;

    public ArraySumTask(int[] array, int start, int end) {
    	
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
    	System.out.println("["+Thread.currentThread().threadId()+"] new ArraySumTask ["+start+":"+end+"]");
    	
        // Base case: small enough to compute sequentially
        if (end - start <= THRESHOLD) {
            long sum = 0;

            for (int i = start; i < end; i++) {
                sum += array[i];
            }

            return sum;
        }

        // Divide the problem into two subproblems
        int middle = start + (end - start) / 2;

        ArraySumTask left =
            new ArraySumTask(array, start, middle);

        ArraySumTask right =
            new ArraySumTask(array, middle, end);

        // Execute left task asynchronously
        left.fork();

        // Compute right task in current thread
        long rightResult = right.compute();

        // Wait for left task and combine results
        long leftResult = left.join();

        return leftResult + rightResult;
    }

   
}
