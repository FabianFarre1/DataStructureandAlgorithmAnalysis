import java.util.*;

public class ProjectScheduler {
    private Map<String, List<String>> adjList;
    private Set<String> tasks;

    public ProjectScheduler() {
        adjList = new HashMap<>();
        tasks = new HashSet<>();
    }

    public void addTask(String task) {
        tasks.add(task);
        adjList.putIfAbsent(task, new ArrayList<>());
    }

    public void addDependency(String prerequisiteTask, String dependentTask) {
        addTask(prerequisiteTask);
        addTask(dependentTask);

        adjList.get(prerequisiteTask).add(dependentTask);
    }

    public List<String> getTaskOrder() {
        LinkedList<String> order = new LinkedList<>();
        Map<String, Integer> state = new HashMap<>();
        for (String task : tasks) {
            state.put(task, 0);
        }

        for (String task : tasks) {
            if (state.get(task) == 0) {
                if (dfsVisit(task, state, order)) {
                    return new ArrayList<>();
                }
            }
        }
        return order;
    }

    private boolean dfsVisit(String task, Map<String, Integer> state, LinkedList<String> order) {
        state.put(task, 1);

        for (String dependent : adjList.getOrDefault(task, new ArrayList<>())) {
            if (state.get(dependent) == 0) {
                if (dfsVisit(dependent, state, order)) {
                    return true;
                }
            } else if (state.get(dependent) == 1) {
                return true;
            }
        }

        state.put(task, 2);
        order.addFirst(task);
        return false;
    }
}