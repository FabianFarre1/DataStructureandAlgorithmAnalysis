import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProjectScheduler scheduler = new ProjectScheduler();

        scheduler.addTask("Analisis");
        scheduler.addTask("Desain UI");
        scheduler.addTask("Coding Backend");
        scheduler.addTask("Testing");
        scheduler.addTask("Deploy");

        scheduler.addDependency("Analisis", "Desain UI");
        scheduler.addDependency("Analisis", "Coding Backend");
        scheduler.addDependency("Desain UI", "Testing");
        scheduler.addDependency("Coding Backend", "Testing");
        scheduler.addDependency("Testing", "Deploy");

        List<String> order = scheduler.getTaskOrder();

        System.out.println("=== Project Task Order (Topological Sort) ===");
        if (order.isEmpty()) {
            System.out.println("Error: Cycle detected in dependencies. Cannot schedule.");
        } else {
            System.out.println("Valid execution order:");
            for (int i = 0; i < order.size(); i++) {
                System.out.println((i + 1) + ". " + order.get(i));
            }
        }

        System.out.println("\n--- Testing Cycle Detection ---");
        ProjectScheduler cyclicScheduler = new ProjectScheduler();
        cyclicScheduler.addDependency("A", "B");
        cyclicScheduler.addDependency("B", "C");
        cyclicScheduler.addDependency("C", "A");
        List<String> cyclicOrder = cyclicScheduler.getTaskOrder();
        if (cyclicOrder.isEmpty()) {
            System.out.println("Successfully detected cycle in: A->B->C->A");
        }
    }
}