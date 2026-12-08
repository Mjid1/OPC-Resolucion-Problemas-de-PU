package problema4;

import java.math.BigDecimal;

public class Simple implements Task {
    private final BigDecimal euros;
    private final int days;

    public Simple(BigDecimal euros, int days) {
        if (euros == null || euros.signum() < 0) {
            throw new IllegalArgumentException("El coste debe ser >= 0");
        }
        if (days < 0) {
            throw new IllegalArgumentException("La duración debe ser >= 0");
        }
        this.euros = euros;
        this.days = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return euros;
    }

    @Override
    public int durationInDays() {
        return days;
    }
}
