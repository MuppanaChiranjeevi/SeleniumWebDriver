package videos42;

import org.testng.annotations.Test;

public class Program97 {


    @Test(priority = -2)
    public void testNegativePriority2() {
        System.out.println("Test with priority -2");
    }
    @Test(priority = -1)
    public void testNegativePriority1() {
        System.out.println("Test with priority -1");
    }
    @Test(priority = 0)
    public void testZeroPriority() {
        System.out.println("Test with priority 0");
    }

    @Test(priority = 1)
    public void testPositivePriority1() {
        System.out.println("Test with priority 1");
    }
    @Test(priority = 2)
    public void testPositivePriority2() {
        System.out.println("Test with priority 2");
    }

    @Test
    public void testDefaultPriority() {
        System.out.println("Test with default priority (0)");
    }
    
}
