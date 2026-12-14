package pl.edu.pio.warehouse;

import org.junit.Assert;
import org.junit.Test;

public class ParcelStackJUnitTest {

    @Test
    public void testPushParcel() {
        defaultParcelStack stack = new defaultParcelStack();
        int testValue = 4;
        stack.pushParcel(testValue);

        int result = stack.peekTop();
        Assert.assertEquals(testValue, result);
    }

    @Test
    public void testIsEmpty() {
        defaultParcelStack stack = new defaultParcelStack();
        boolean result = stack.isEmpty();
        Assert.assertEquals(true, result);

        stack.pushParcel(888);

        result = stack.isEmpty();
        Assert.assertEquals(false, result);
    }

    @Test
    public void testIsFull() {
        defaultParcelStack stack = new defaultParcelStack();
        final int STACK_CAPACITY = 12;
        for (int i = 0; i < STACK_CAPACITY; i++) {
            boolean result = stack.isFull();
            Assert.assertEquals(false, result);
            stack.pushParcel(888);
        }

        boolean result = stack.isFull();
        Assert.assertEquals(true, result);
    }

    @Test
    public void testPeekTop() {
        defaultParcelStack stack = new defaultParcelStack();
        final int EMPTY_STACK_VALUE = -1;

        int result = stack.peekTop();
        Assert.assertEquals(EMPTY_STACK_VALUE, result);

        int testValue = 4;
        stack.pushParcel(testValue);

        result = stack.peekTop();
        Assert.assertEquals(testValue, result);
        result = stack.peekTop();
        Assert.assertEquals(testValue, result);
    }

    @Test
    public void testPopParcel() {
        defaultParcelStack stack = new defaultParcelStack();
        final int EMPTY_STACK_VALUE = -1;

        int result = stack.popParcel();
        Assert.assertEquals(EMPTY_STACK_VALUE, result);

        int testValue = 4;
        stack.pushParcel(testValue);

        result = stack.popParcel();
        Assert.assertEquals(testValue, result);
        result = stack.popParcel();
        Assert.assertEquals(EMPTY_STACK_VALUE, result);
    }

}
