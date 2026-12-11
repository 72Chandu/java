import org.example.Cal;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestCal {
    @Test
    public void testCal(){
        Cal cal=new Cal();
        int actualResult=cal.divide(10,5);
        int expectedResult=5;
        assertEquals(expectedResult,actualResult);
    }
}
