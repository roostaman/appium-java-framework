package tests.demo;

import core.base.BaseTest;
import org.junit.jupiter.api.Test;

public class DemoTest extends BaseTest {

    @Test
    public void testDemoFirst() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testDemoSecond() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
