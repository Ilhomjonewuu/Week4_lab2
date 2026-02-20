public class StepCounterTest {
    public static void main(String[] args) {
        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();
        userA.walk(1000);
        userB.walk(2000);
        System.out.println("User A steps: " + userA.getIndividualSteps());
        System.out.println("User B steps: " + userB.getIndividualSteps());
        System.out.println("Total steps : " + StepCounter.getTotalSteps());
        StepCounter.resetGlobalSteps();
        System.out.println("\nAfter reset:");
        System.out.println("Total steps : " + StepCounter.getTotalSteps());
    }
}