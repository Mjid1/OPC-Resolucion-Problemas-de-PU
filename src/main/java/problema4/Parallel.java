package problema4;

public class Parallel extends Composed implements Task {

    @Override
    public int durationInDays() {
        int max = 0;
        for (Task subtask : getSubtasks()) {
            max = Math.max(max, subtask.durationInDays());
        }
        return max;
    }
}
