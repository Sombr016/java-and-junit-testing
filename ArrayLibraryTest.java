
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

//-------------------------------------------------------------------------
/** .
 * Test class for ArrayLibrary.
 * @author Jacob Kilcrease.
 * @version 2024.01.31.
 */
public class ArrayLibraryTest
{
    //~ Setup .................................................................

    //~ Instance/static variables .............................................
    private int nums[];
    private int noDup[];
    private int one[];
    private int blank[];
    private int emp[];

    // ----------------------------------------------------------
    /** .
     * Creates new arrays for testing the methods.
     */
    @Before
    public void setUp()
    {
        nums = new int[]{100, 45, 149, 250, 128, -5, 49, 45};
        noDup = new int[]{100, 45, 149, 250, 128, -5, 49};
        one = new int[]{55};
        emp = new int[]{};
    }

    //~ Public Methods ........................................................
    // ----------------------------------------------------------
    /** .
     * Check that findLargest() does indeed find the largest value.
     */
    @Test
    public void checkFindLargest()
    {
        // leave this next line here and ignore it.
        new ArrayLibrary();

        // Your testing should call ArrayLibrary as
        // shown below...
        int found = ArrayLibrary.findLargest(nums);
        int single = ArrayLibrary.findLargest(one);
        int empty = ArrayLibrary.findLargest(emp);
        int testNull = ArrayLibrary.findLargest(blank);

        // and then add an assert
        assertEquals(3, found);
        assertEquals(0, single);
        assertEquals(-1, empty);
        assertEquals(-1, testNull);
    }

    // ----------------------------------------------------------
    /** .
     * Check that findSmallest() does indeed find the smallest value.
     */
    @Test
    public void checkFindSmallest()
    {
        // Your testing should call ArrayLibrary as
        // shown below...
        int found = ArrayLibrary.findSmallest(nums);
        int single = ArrayLibrary.findLargest(one);
        int empty = ArrayLibrary.findSmallest(emp);
        int testNull = ArrayLibrary.findSmallest(blank);

        // and then add an assert
        assertEquals(5, found);
        assertEquals(0, single);
        assertEquals(-1, empty);
        assertEquals(-1, testNull);
    }

    // ----------------------------------------------------------
    /**
     * Check that isContained() does indeed find the value of x in the array.
     */
    @Test
    public void checkIsContained()
    {
        // Your testing should call ArrayLibrary as
        // shown below...
        boolean found = ArrayLibrary.isContained(nums, 45);
        boolean notFound = ArrayLibrary.isContained(nums, 99999);
        boolean empty = ArrayLibrary.isContained(emp, 45);
        boolean testNull = ArrayLibrary.isContained(blank, 45);

        // and then add an assert
        assertEquals(true, found);
        assertEquals(false, notFound);
        assertEquals(false, empty);
        assertEquals(false, testNull);

    }

    // ----------------------------------------------------------
    /** .
     * Check that appearsMultipleTimes() does indeed find the value of x
     * multiple times in the array.
     */
    @Test
    public void checkAppearsMultipleTimes()
    {
        // Your testing should call ArrayLibrary as
        // shown below...
        boolean found = ArrayLibrary.appearsMultipleTimes(nums, 45);
        boolean notFound = ArrayLibrary.appearsMultipleTimes(nums, 9999);
        boolean empty = ArrayLibrary.appearsMultipleTimes(emp, 45);
        boolean testNull = ArrayLibrary.appearsMultipleTimes(blank, 45);

        // and then add an assert
        assertEquals(true, found);
        assertEquals(false, notFound);
        assertEquals(false, empty);
        assertEquals(false, testNull);
    }

    // ----------------------------------------------------------
    /** .
     * Check that hasDuplicates() does indeed find duplicates in the array.
     */
    @Test
    public void checkHasDuplicates()
    {
        // Your testing should call ArrayLibrary as
        // shown below...
        boolean found = ArrayLibrary.hasDuplicates(nums);
        boolean notFound = ArrayLibrary.hasDuplicates(noDup);
        boolean empty = ArrayLibrary.hasDuplicates(emp);
        boolean testNull = ArrayLibrary.hasDuplicates(blank);

        // and then add an assert
        assertEquals(true, found);
        assertEquals(false, notFound);
        assertEquals(false, empty);
        assertEquals(false, testNull);
    }

    // ----------------------------------------------------------
    /** .
     * Check that sumAll() returns the sum of all values in the array.
     */
    @Test
    public void checkSumAll()
    {
        // Your testing should call ArrayLibrary as
        // shown below...
        int sum = ArrayLibrary.sumAll(nums);
        int empty = ArrayLibrary.sumAll(emp);
        int testNull = ArrayLibrary.sumAll(blank);

        // and then add an assert
        assertEquals(761, sum);
        assertEquals(0, empty);
        assertEquals(0, testNull);
    }

    // ----------------------------------------------------------
    /** .
     * Check that average() returns the average of all values in the array.
     */
    @Test
    public void checkAverage()
    {
        // Your testing should call ArrayLibrary as
        // shown below...
        double ave = ArrayLibrary.average(nums);
        double empty = ArrayLibrary.average(emp);
        double testNull = ArrayLibrary.average(blank);

        // and then add an assert
        assertEquals(95.125, ave, 0.00001);
        assertEquals(Double.NaN, empty, 0.0001);
        assertEquals(Double.NaN, testNull, 0.000001);
    }
}
