package lab3;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import balloon.Balloon;

/**
 * 
 * @author Sara Theriault
 *Balloon  = passes all tests
 *Balloon1 = fails testPop, testPopInitial, testRadius (isPopped method has error)
 *           may have been declared incorrectly or something similar
 *Balloon2 = will blow up again after being popped which is not supposed to happen
 *Balloon3 = Fails testBlow (radius is incorrect, should be 0 but is 6)
 *Balloon4 = Fails testDeflate (should not be popped but comes up as so)
 */

public class BalloonTests {
	
    @Test 
    public void testRadius() {
    	Balloon b = new Balloon(5);
    	assertEquals(0, b.getRadius());
    	b.blow(6);
    	assertEquals(0, b.getRadius());
    	Balloon b2 = new Balloon(200);
    	b2.blow(100);
    	//System.out.println(b2.getRadius());
    	assertEquals(100, b2.getRadius());
    }
    
    @Test
    public void testPopInitial() {
    	Balloon b = new Balloon(5);
    	assertEquals(false, b.isPopped());
    	b.blow(7);
    	assertEquals(true, b.isPopped());
    }
    
    @Test
    public void testBlow() {
    	Balloon b = new Balloon(10);
    	b.blow(5);
    	assertEquals(5, b.getRadius());
    	assertEquals(false, b.isPopped());
    	b.blow(6);
    	System.out.println(b.getRadius());
    	assertEquals(0, b.getRadius());
    	assertEquals(true, b.isPopped());
    	
    }
    
    @Test
    public void testDeflate() {
    	Balloon b = new Balloon(10);
    	b.deflate();
    	assertEquals(0, b.getRadius());
    	//System.out.println(b.isPopped());
    	assertEquals(false, b.isPopped());
    	b.blow(3);
    	assertEquals(false, b.isPopped());
    	assertEquals(3, b.getRadius());
    	//System.out.println(b.getRadius());
    	//System.out.println(b.isPopped());
    }
    
    @Test
    public void testPop() {
    	Balloon b = new Balloon(5);
    	b.blow(6);
    	assertEquals(true, b.isPopped());
    	b.blow(4);
    	//System.out.println(b.isPopped());
    	assertEquals(true, b.isPopped());
    	Balloon b2 = new Balloon(200);
    	b2.blow(78);
    	assertEquals(false, b2.isPopped());
    	b2.pop();
    	assertEquals(true, b2.isPopped());
    	assertEquals(0, b2.getRadius());
    }
    
    @Test
    public void testBalloon2() {
    	Balloon b = new Balloon(1);
        b.blow(1);
        b.deflate();
        b.blow(2);
        b.blow(1);
        assertEquals(0, b.getRadius());
    }


}
