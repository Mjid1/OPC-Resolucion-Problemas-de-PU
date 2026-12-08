package problema4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Composed implements Task {
    private final List<Task> subtasks = new ArrayList<>();

    public void addSubtask(Task subtask) {
        if (subtask == null) {
            throw new IllegalArgumentException("La subtarea no puede ser null");
        }
        if (subtask == this) {
            throw new IllegalArgumentException("Una tarea no puede ser subtarea de sí misma");
        }
        subtasks.add(subtask);
    }

    @Override
    public BigDecimal costInEuros() {
        BigDecimal total = BigDecimal.ZERO;
        for (Task subtask : subtasks) {
            total = total.add(subtask.costInEuros());
        }
        return total;
    }

    protected List<Task> getSubtasks() {
        return Collections.unmodifiableList(subtasks);
    }
}
