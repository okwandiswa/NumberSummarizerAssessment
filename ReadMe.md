# NumberRangeSummarizerImplementation.java

### Assumptions
1. Elements may contain whitespace
2. collect("") returns an empty unmodifiable list
3. Invalid numeric elements throw a NumberFormatException
4. Duplicates are removed
5. Consecutive integers are summarized as ranges using "start-end"
6. Zeros and negatives are supported


### Features
1. Parses, trims, deduplicates, and sorts input using Java Streams (mapToInt, distinct, sorted)
2. Produces compact summaries with StringJoiner and a small helper formatRange(start, end)


# NumberRangeSummarizerImplementationTest.java

### Assumptions
1. JUnit 5 in pom.xml
2. Tests expect collect("1,a,2") and other invalid inputs to throw a NumberFormatException
3. Tests expect collect("1 2 3") to throw an exception since elements are not comma-separated



### Features
1. Verifies example input provided
2. Handles empty and null entries
3. Verifies deduplication and sorting
4. Verifies invalid input throws exception
5. Verifies that leading commas and spaces are ignored
6. Verifies that negatives through zero collapse correctly
7. Verifies that non-consecutive numbers are not merged"# NumberSummarizerAssessment" 
