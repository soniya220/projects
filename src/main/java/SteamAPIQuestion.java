import org.omg.CORBA.ORB;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SteamAPIQuestion {
    public static void main(String[] arg) {
        //find duplicate element in the list
        List<Integer> numbers = Arrays.asList(1, 3, 5, 3, 2, 1);
        Set<Integer> unique = new HashSet<>();
        Set<Integer> duplicates = numbers.stream().filter(n -> !unique.add(n)).collect(Collectors.toSet());
        System.out.println(duplicates);

        //Group a list of strings based on their length
        List<String> list = Arrays.asList("Java", "Stream", "API", "code", "Fun");
        Map<Integer, List<String>> groupByLength = list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(groupByLength);
        //Output {3=[API, Fun], 4=[Java, code], 6=[Stream]}

        //given a list of lists, flatten it into single list
        List<List<Integer>> listOfLists = Arrays.asList(Arrays.asList(1, 3, 5), Arrays.asList(5, 3, 7, 3, 9), Arrays.asList(6, 7, 8, 9));
        List<Integer> Flattenedlist = listOfLists.stream().flatMap(List::stream).collect(Collectors.toList());
        //System.out.println(Flattenedlist);
        // [1, 3, 5, 5, 3, 7, 3, 9, 6, 7, 8, 9]

        //Concatenate Strings
        List<String> words = Arrays.asList("Soniya", "is", "software", "Engineer");
        //String concat= words.stream().collect(Collectors.joining());
        //or
        String concatenated = words.stream().reduce("", (s1, s2) -> s1 + " " + s2).trim();

        System.out.println(concatenated);
        //Find the longest String

        List<String> list2 = Arrays.asList("Java", "Stream", "GeekforSeek", "development");
        Optional<String> longString = list2.stream().reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2);
        System.out.println(longString);

        // Even Numbers
        List<Integer> list3 = Arrays.asList(1, 5, 6, 8, 2, 10);
        String evenNum = list3.stream().filter(n -> n % 2 == 0).sorted().map(String::valueOf).collect(Collectors.joining(","));
        //System.out.println(evenNum);
        //OR
        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenNumbers = num.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
        //System.out.println(evenNumbers);
        //Find the maximum number from a list of integers.

        List<Integer> list4 = Arrays.asList(1, 3, 3, 8, 0, 6, 8);
        Integer maxmax = list4.stream().sorted(Comparator.reverseOrder()).findFirst().orElse(0);
        System.out.println(maxmax);
        Integer max = list4.stream().max(Integer::compare).orElse(0);
        System.out.println(max);

        //Sort a list of integers in descending order.
        List<Integer> list5 = Arrays.asList(1, 3, 3, 8, 0, 6, 8);
        List<Integer> sortedElements = list5.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sortedElements);

        // Count strings starting with a specific prefix, e.g., “A”.
        List<String> listOfString = Arrays.asList("Apple", "orange", "Alex", "mango", "ayush", "banana");
        Long countOfNameStartWithA = listOfString.stream().filter(n -> n.toLowerCase().startsWith("a")).count();
        System.out.println(countOfNameStartWithA);

        //Find the first non-repeated character in a string.

        String input = "swiss";
        Optional<Character> firstNonRepeated = input.chars().mapToObj(c -> (char) c).filter(s -> input.indexOf(s) == input.lastIndexOf(s)).findFirst();
        System.out.println(firstNonRepeated);


//frequency of char
        Map<Character, Long> freq = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(freq);
//Convert all strings in a list to uppercase.
        List<String> names = Arrays.asList("java", "stream", "api");
        List<String> nameWithUpperCase = names.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
        System.out.println(nameWithUpperCase);
//OR
        List<String> name = Arrays.asList("java", "stream", "api");
        List<String> uppercaseNames = name.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(uppercaseNames);
//Calculate the sum of all numbers in a list.
        List<Integer> number = Arrays.asList(1, 2, 3, 4, 5);
        long n = number.stream().collect(Collectors.summarizingInt(Integer::intValue)).getSum();
        //OR
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);
//OR
        int sum2 = number.stream().reduce(0, Integer::sum);
        System.out.println("sum2" + sum2);

        //Check if any string in a list contains “API”.
        List<String> strings = Arrays.asList("Java", "Stream API", "Lambda");
        boolean b = strings.stream().anyMatch(s -> s.contains("API"));
        System.out.println(b);

        //Identify duplicate elements in a list.
        List<Integer> numb = Arrays.asList(1, 2, 3, 4, 2, 5, 1);
        Set<Integer> s = numb.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(n1 -> n1.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toSet());
        System.out.println(s);
        //OR
        Set<Integer> unique1 = new HashSet<>();
        Set<Integer> duplicatesEl = numb.stream().filter(n2 -> !unique1.add(n2)).collect(Collectors.toSet());
        System.out.println(duplicatesEl);

        //Group a list of strings based on their length.
        //compare the length
        List<String> word = Arrays.asList("Java", "Stream", "API", "Code", "Fun");
        Map<Integer, List<String>> strGroup = word.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(strGroup);

        //Given a list of lists, flatten it into a single list.
        List<List<Integer>> listOfList = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5), Arrays.asList(6, 7, 8, 9));

        List<Integer> flatList = listOfList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(flatList);

        //Concatenate all strings in a list into a single string.
        List<String> word1 = Arrays.asList("Stream", "API", "is", "powerful");
        String concatenate = word1.stream().reduce("", (s1, s2) -> s1 + "" + s2).trim();
        System.out.println(concatenate);

        //Find the longest string in a list.

        List<String> word3 = Arrays.asList("Java", "Stream", "API", "Development");
        Optional<String> longStr = word3.stream().max(Comparator.comparing(String::length));
        //OR
        Optional<String> longestStr = word3.stream().reduce((w1, w2) -> w1.length() > w2.length() ? w1 : w2);
        System.out.println(longestStr);

        //Count the frequency of each character in a string.
        String in1 = "success";
        Map<Object, Long> freqency2 = in1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(freqency2);

        //Use parallel streams to compute the sum of numbers.
        List<Integer> numb2 = Arrays.asList(1, 2, 3, 4, 5);
        Optional<Integer> parallelSt = numb2.parallelStream().reduce((a, a1) -> a + a1);
        System.out.println(parallelSt);

        //Remove null values from a list using filter.
        List<String> list6 = Arrays.asList("Java", null, "Stream", null, "API");
        List<String> nullRemove = list6.stream().filter(Objects::nonNull).collect(Collectors.toList());
        System.out.println(nullRemove);

        // Calculate the average of a list of integers.
        List<Integer> number2 = Arrays.asList(10, 20, 30, 40, 50);
        Double avgVal = number2.stream().collect(Collectors.averagingDouble(Integer::intValue));
        //    OR
        Double avgVal1 = number2.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println(avgVal1);
//Convert a list of strings into a map with the string as the key and its length as the value.
        List<String> word4 = Arrays.asList("Java", "Stream", "API");
        Map<String, Integer> covertList = word4.stream().collect(Collectors.toMap(wo -> wo, String::length));
        //System.out.println(covertList);

        //Partition a list of numbers into even and odd.
        List<Integer> number5 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<Boolean, List<Integer>> partitioned = number5.stream().collect(Collectors.partitioningBy(n2 -> n2 % 2 == 0));

        //System.out.println(partitioned);
       /* "Pen",, "Pen","Pen","Pen","Pen", "Pencil","Pencil",  "Note Book","Note Book", "Note Book", "Eraser", "Eraser",
            Java 8 program to find the most repeated element in the above list and then check if the most repeated element is also the longest string in the list or not
*/
        List<String> items = Arrays.asList("Pen", "Pen", "Pen", "Pen", "Pen", "Pencil", "Pencil", "Note Book", "Note Book", "Note Book", "Eraser", "Eraser");

        // Step 1: Count frequency of each element
        Map<String, Long> frequencyMap = items.stream().collect(Collectors.groupingBy(i -> i, Collectors.counting()));

        // Step 2: Find the most repeated element
        String mostRepeated = frequencyMap.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();

        long maxCount = frequencyMap.get(mostRepeated);

        // Step 3: Find the longest string in the list
        String longestString = items.stream().max(Comparator.comparingInt(String::length)).get();

        // Step 4: Check if most repeated is also the longest
        boolean isSame = mostRepeated.equals(longestString);

        // Output
        System.out.println("Most Repeated Element: " + mostRepeated + " (Count: " + maxCount + ")");
        System.out.println("Longest String: " + longestString);
        System.out.println("Is the most repeated element also the longest? " + isSame);
       //Find Maximum Value
        List<Integer> list7 = Arrays.asList(5, 10, 47, 5);
        Optional<Integer> max2 = list7.stream().max(Integer::compareTo);

        //Find Minimum Value
        Optional<Integer> min = list7.stream().min(Integer::compareTo);
        System.out.println(min);

        //Find Sum of All Numbers
        int sumNumber = list7.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sumNumber);

        // Find Average
        OptionalDouble Avg = list7.stream().mapToInt(Integer::intValue).average();
        System.out.println(Avg);

        // Remove Duplicates
        List<Integer> removeDuplcate = list7.stream().distinct().collect(Collectors.toList());
        System.out.println(removeDuplcate);

        // Sort in Ascending/Descending Order
        List<Integer> sortedAs = list7.stream().sorted().collect(Collectors.toList());
        List<Integer> sortedDe = list7.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("SortedAs" + sortedAs + "SortedDe" + sortedDe);

        //Find Second Highest Number
        int secondHigh = list7.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondHigh);

        //Group Strings by Length
        List<String> listString = Arrays.asList("Java", "Java", "API", "SpringBoot", "Microservices");
        Map<Integer, List<String>> stringByLength = listString.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(stringByLength);

        //Count Frequency of Elements
        Map<String, Long> frequencyOfElement = listString.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyOfElement);
//How do you find all duplicate elements with their count from a list of strings using the Stream API?
        List<String> word9 = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");

        Map<String, Long> duplicateCounts = word9.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(duplicateCounts);

        List<String> duplicatesE = duplicateCounts.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println(duplicatesE);

    //You have a List<List<String>>. How do you flatten it into a single List<String>?
        List<List<String>> nestedList = Arrays.asList(
                Arrays.asList("Java", "Python"),
                Arrays.asList("C++", "JavaScript"),
                Arrays.asList("C#", "Go"));
      List<String> flatten= nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(flatten);

        //intput {1,1,2,3,2,3,4,5,3,2,1} output {1,1,2,2,3,3,4,5}

        List<Integer> listOfInt= Arrays.asList(1,1,2,3,2,3,4,5,3,2,1);
        Map<Integer, Long> frequency = listOfInt.stream().collect(Collectors.groupingBy(Function.identity(),TreeMap::new , Collectors.counting()));
        System.out.println(frequency);//{1=3, 2=3, 3=3, 4=1, 5=1}
       String result = frequency.entrySet().stream().flatMap(e-> IntStream.range(0,Math.min(e.getValue().intValue(),2)).mapToObj(i->String.valueOf(e.getKey()))).collect(Collectors.joining(",","(",")"));
       System.out.println(result);//(1,1,2,2,3,3,4,5)

        //input {1,1,0,0,1,0} output {0,0,0,1,1,1}
        int[] arr ={1,1,0,0,1,0};
        int count0=0;
        int count1=0;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                count0++;
            }
            else
            {
                count1++;
            }
        }
        int index =0;
        for(int i=0;i<count0;i++)
        {
            arr[index++]=0;
        }
        for(int i=0;i<count1;i++)
        {
            arr[index++]=1;
        }
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }

        //OR
        int[] sorted= arr.clone();
        Arrays.sort(sorted);
        System.out.println(Arrays.toString(sorted));

        //find all numbers starts with  5 using java 8

        List<Integer> intList= Arrays.asList(12,45,22,50,55,56,51);
        List<Integer> startWith5 =intList.stream().filter(Objects::nonNull).filter(e-> String.valueOf(e).startsWith("5")).collect(Collectors.toList());
        System.out.println(startWith5);

        //find the duplicates number in integer List
        List<Integer> listOfDuplicates= Arrays.asList(1,4,1,2,3,1,34,5,67,1,35,3);
        Map<Integer, Long> duplicatesInt= listOfDuplicates.stream().collect(Collectors.groupingBy(Function.identity(),TreeMap::new, Collectors.counting()));
        System.out.println("duplicatesInt " + duplicatesInt);
        List<Integer> freque=   duplicatesInt.entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println("freque " + freque);
        //OR
        Set<Integer> unique3= new HashSet<>();
       List<Integer> ls=listOfDuplicates.stream().filter(num2->! unique3.add(num2)).distinct().collect(Collectors.toList());
        System.out.println(ls);

        //find the min /max value for integer list using java 8
       Integer intMin= listOfDuplicates.stream().max(Comparator.comparingInt(Integer::intValue)).orElse(0);
        System.out.println(intMin);

    }

}
