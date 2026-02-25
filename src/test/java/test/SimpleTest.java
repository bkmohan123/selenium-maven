package test;

import org.testng.Assert;
import org.testng.annotations.*;

public class SimpleTest {

    @BeforeMethod
    public void setup() {
        System.out.println("Before Method Executed");
    }

    @Test
    public void testAddition() {
        int result = 5 + 3;
        System.out.println("Addition Result: " + result);
        Assert.assertEquals(result, 8);
    }

    @Test
    public void testSubtraction() {
        int result = 10 - 5;
        System.out.println("Subtraction Result: " + result);
        Assert.assertEquals(result, 5);
    }

    @AfterMethod
    public void teardown() {
        System.out.println("After Method Executed");
    }
}