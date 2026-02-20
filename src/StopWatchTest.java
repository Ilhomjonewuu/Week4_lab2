public class StopWatchTest {
    public static void main(String[] args) {
        final int iterations = 1000000;
        final int number = 20;
        StopWatch stopwatch = new StopWatch();
        stopwatch.start();
        for (int i = 0; i < iterations; i++) {
            MathTool.factorialRecursive(number);
        }
        stopwatch.stop();
        long recursiveTime = stopwatch.getElapsedTime();
        stopwatch.start();
        for (int i = 0; i < iterations; i++) {
            MathTool.factorialIterative(number);
        }
        stopwatch.stop();
        long iterativeTime = stopwatch.getElapsedTime();
        System.out.println("Recursive time: " + recursiveTime );
        System.out.println("Iterative time: " + iterativeTime);
    }
}
