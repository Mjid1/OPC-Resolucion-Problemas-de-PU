package problema4;

import java.math.BigDecimal;

/**
 * Doble de Task con coste y duración fijados por el test, para probar las
 * tareas compuestas sin depender de Simple.
 */
class TaskStub implements Task {
    private BigDecimal cost;
    private int days;

    TaskStub(String cost, int days) {
        this.cost = new BigDecimal(cost);
        this.days = days;
    }

    void setCost(String cost) {
        this.cost = new BigDecimal(cost);
    }

    void setDays(int days) {
        this.days = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return cost;
    }

    @Override
    public int durationInDays() {
        return days;
    }
}
