package testproject;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AggregatorTest {

    @Test
    public void testInitialState() {
        Aggregator agr = new Aggregator();
        assertThat(agr.getSum()).isZero();
    }

    @Test
    public void testSingleAddition() {
        Aggregator agr = new Aggregator();
        double val = 20;
        agr.addValue(val);
        assertThat(agr.getSum()).isEqualTo(val);
    }

    @Test
    public void testMultipleAdditions() {
        Aggregator agr = new Aggregator();
        double val = 15;
        agr.addValue(val);
        agr.addValue(val);
        assertThat(agr.getSum()).isEqualTo(val * 2);
    }

    @Test
    void testReset() {
        Aggregator aggregator = new Aggregator();
        aggregator.addValue(5.0);
        aggregator.addValue(3.0);
        assertEquals(8.0, aggregator.getSum());

        // Вызываем reset и проверяем, что сумма обнулилась
        aggregator.reset();
        assertEquals(0.0, aggregator.getSum());
    }
}
