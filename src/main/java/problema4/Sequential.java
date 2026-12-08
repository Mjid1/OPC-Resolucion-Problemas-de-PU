package problema4;

public class Sequential extends Composed implements Task {

    @Override
    public int durationInDays() {
        int total = 0;
        for (Task subtask : getSubtasks()) {
            total += subtask.durationInDays();
        }
        return total;
    }
}
