package numberrangesummarizer;

import java.util.*;

public class NumberRangeSummarizerImplementation implements NumberRangeSummarizer {

    public static void main(String[] args){
        //create scanner object and store in scanner reference variable
        Scanner input = new Scanner(System.in);

        // declare and initialize userEntry string variable
        String userEntry = "";

        // get the numbers as a string, separated by a comma
        // once user is done with entering the number, they hit enter
        System.out.println("Please enter multiple numbers, separated by comma's (hit enter to stop) ");
        userEntry = input.nextLine();
        input.close();

        // implementation
        NumberRangeSummarizerImplementation impl = new NumberRangeSummarizerImplementation();
        Collection<Integer> numbers = impl.collect(userEntry);
        String summary = impl.summarizeCollection(numbers);

        System.out.println("Entry is: " + userEntry);
        System.out.println("Summary is " + summary);
    }

    @Override
    public Collection<Integer> collect(String input) {

        // if the input is empty then return an empty immutable list
        // Avoids NullPointerException
        if (input == null || input.trim().isEmpty()) {
            return List.of();
        }

        // split input string on commas, produce array of substrings
        return Arrays.stream(input.split(","))
                // remove leading and trailing white space from each substring
                .map(String::trim)
                // remove accidental blanks if string has ",,"
                .filter(s -> !s.isEmpty())
                // convert each substring into an int
                .mapToInt(Integer::parseInt)
                // remove duplicates from the stream
                .distinct()
                // sort integers in ascending order
                .sorted()
                //convert int values into integer objects
                .boxed()
                // collect results into an immutable list
                .toList();
    }

    @Override
    public String summarizeCollection(Collection<Integer> input) {
        // if input is null return empty string
        if (input == null || input.isEmpty()) return "";
        // Convert the collection into a list for access by index
        List<Integer> nums = new ArrayList<>(input);
        // sort numbers in ascending order
        Collections.sort(nums);
        // build comma separated result
        StringJoiner joiner = getStringJoiner(nums);
        // convert joined elements to a final string summary
        return joiner.toString();
    }

    // Helpers
    private static StringJoiner getStringJoiner(List<Integer> nums) {
        StringJoiner joiner = new StringJoiner(", ");

        int start = nums.get(0), previous = start;
        // iterate from the second element
        for (int i = 1; i < nums.size(); i++) {
            int current = nums.get(i);
            // if the current is not consecutive with the previous then previous range ends
            if (current != previous + 1) {
                joiner.add(formatRange(start, previous));
                // reset the start to the current number
                start = current;
            }
            previous = current;
        }
        // add the last range, after loop
        joiner.add(formatRange(start, previous));
        return joiner;
    }

    private static String formatRange(int start, int end) {
        // if the range has the same number, return as single value, otherwise return in range format
        return (start == end) ? String.valueOf(start) : start + "-" + end;
    }
}
