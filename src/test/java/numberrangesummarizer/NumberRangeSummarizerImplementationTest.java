package numberrangesummarizer;

import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class NumberRangeSummarizerImplementationTest {
    // set up env and assumptions
    NumberRangeSummarizer impl = new NumberRangeSummarizerImplementation();

    @Test
    public void splitToSubstring(){
        String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertEquals(
                "1, 3, 6-8, 12-15, 21-24, 31",
                summary,
                "summarizeCollection should compress consecutive runs"
        );
    }

    @Test
    public void emptyString(){
        // run app
        Collection<Integer> collectedFromEmpty = impl.collect("");
        Collection<Integer> collectedFromNull = impl.collect(null);
        String summaryEmpty = impl.summarizeCollection(collectedFromEmpty);
        String summaryNull = impl.summarizeCollection(null);

        // verify the results
        assertTrue(collectedFromEmpty.isEmpty(), "collect should return empty list for empty input");
        assertTrue(collectedFromNull.isEmpty(), "collect should return empty list for null input");
        assertEquals("", summaryEmpty, "summary should be empty for empty collection");
        assertEquals("", summaryNull, "summary should be empty for null collection");
    }

    @Test
    public void notCommaSeparatedInput(){
        String input = "1 2 3"; // spaces instead of commas

        // run app
        // verify results
        assertThrows(
                NumberFormatException.class,
                () -> impl.collect(input),
                "collect should fail on non-comma-separated integers when using Integer.parseInt"
        );
    }

    @Test
    public void duplicatedInput(){
        String input = "1,1,2,3,3,3,5";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(
                List.of(1, 2, 3, 5),
                collected,
                "collect should dedupe and sort"
        );
        assertEquals("1-3, 5", summary, "summary should compress 1,2,3 into 1-3");
    }

    @Test
    public void lettersInsteadOfNumbersInput(){
        String input = "1,a,2,b,3";

        // run app
        // verify the results
        assertThrows(
                NumberFormatException.class,
                () -> impl.collect(input),
                "collect should throw on non-numeric tokens when using Integer.parseInt"
        );
    }

    @Test
    public void leadingAndTrailingCommasAndSpaces() {
        String input = " , 1,  2 ,3 , ";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(1, 2, 3), collected, "collect should ignore empty tokens and whitespace");
        assertEquals("1-3", summary, "summary should compress consecutive runs");
    }

    @Test
    public void rangeOfTwoIsHyphenated() {
        String input = "1,2";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(1, 2), collected);
        assertEquals("1-2", summary, "two consecutive numbers should form a hyphenated range");
    }

    public void negativesAndZeroCollapseIntoRange() {
        String input = "-2,-1,0,1,2";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(-2, -1, 0, 1, 2), collected);
        assertEquals("-2-2", summary, "consecutive negatives through zero should compress");
    }

    @Test
    public void unsortedAndDuplicatedInputBecomesSortedDeduped() {
        String input = "5,4,4,3,2,1";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(1, 2, 3, 4, 5), collected, "collect should sort and dedupe");
        assertEquals("1-5", summary);
    }

    @Test
    public void emptyTokensIgnored() {
        String input = "1,,2, ,3";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(1, 2, 3), collected, "collect should ignore empty tokens");
        assertEquals("1-3", summary);
    }

    @Test
    public void plusSignIsAcceptedByParseInt() {
        // set up env and assumptions
        String input = "1,+2,+3";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(1, 2, 3), collected);
        assertEquals("1-3", summary);
    }

    @Test
    public void largeGapNotMerged() {
        String input = "1,3,6,8";

        // run app
        Collection<Integer> collected = impl.collect(input);
        String summary = impl.summarizeCollection(collected);

        // verify the results
        assertIterableEquals(List.of(1, 3, 6, 8), collected);
        assertEquals("1, 3, 6, 8", summary, "non-consecutive numbers should not be merged");
    }

    @Test
    public void overflowNumberThrows() {
        // 2147483648 = Integer.MAX_VALUE + 1
        String input = "2147483648";

        // run app + verify the results
        assertThrows(NumberFormatException.class,
                () -> impl.collect(input),
                "parseInt should throw on integer overflow");
    }

}
