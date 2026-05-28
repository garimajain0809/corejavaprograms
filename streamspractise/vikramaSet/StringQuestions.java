package streamspractise.vikramaSet;

import java.util.*;
import java.util.stream.Collectors;


public class StringQuestions {
    public static void main(String[] args) {


//    Remove duplicates from string and return in same order.
//        Approach-1
        String inputString = "banana";
       Map<Character,Long> map=inputString.chars()
               .mapToObj(ch->(char)ch)
               .collect(
                        Collectors.groupingBy(ch->ch ,
                                LinkedHashMap::new,
                        Collectors.counting())
                );
       String uniqueString=map.entrySet().stream()
               .map(entry->String.valueOf(entry.getKey()))
               .collect(Collectors.joining(""));
        System.out.println("Unique String - "+uniqueString);

//        Approch-2
       String uniqueString2=inputString.chars()
                .distinct()
                .mapToObj(ch->String.valueOf((char)ch))
                .collect(Collectors.joining(""));
        System.out.println("UniqueString 2 "+ uniqueString2);



//        Given a sentence find the word that has the highest length
        // Approach 1
        String inputSentence ="find the word that has the highest garimaa length";
        Map.Entry<String,Integer>highestLengthWord=Arrays.stream(
                inputSentence.split("\\s+")  // String[]
        ) // Stream<String[]>
                .collect(Collectors.toMap(
                        word->word,
                        word->word.length(),
                        (existing,replacement)->existing

                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow(()->new NoSuchElementException("No such element exists ! "));

        System.out.println("Highest Length Word "+highestLengthWord.getKey());

//        Approach 2

       String highestWordLength2=Arrays.stream(inputSentence.split("\\s+")) // Stream<String[]>
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println("Highest Length Word "+highestWordLength2);

//      Myfav-Given a sentence find the word that has the 2nd (Nth) highest length
        // Approach 1
        // Here this will work only if all are unique strings else appraoch 2 will work

        Arrays.stream(inputSentence.split("\\s+"))
                .sorted(Comparator.comparingInt(String::length).reversed() )
                .skip(1)
                .findFirst();


        int n=2;
        List<String>sortedSentence=Arrays.stream(inputSentence.split("\\s+"))
                .sorted(Comparator.comparingInt(String::length).reversed())
                .collect(Collectors.toList());
              String nHighest=sortedSentence.stream()
                .filter(word->sortedSentence.indexOf(word)==n-1)
                .findFirst().orElse("");
        System.out.println("N th Highest "+ nHighest);

        // Approach 2
       List<Integer>srotedLength=Arrays.stream(inputSentence.split("\\s+"))
               .map(word->word.length())
               .distinct()
               .sorted(Comparator.reverseOrder())
               .toList();
        System.out.println("sortedlength "+ srotedLength);
      String nthHighest=Arrays.stream(inputSentence.split("\\s+"))
               .filter(word->word.length()==srotedLength.get(n-1))
               .findFirst().orElse("");
        System.out.println("nthlargest "+ nthHighest);

//        Find the length of the longest word
       int largestLength=Arrays.stream(inputSentence.split("\\s+"))
                .collect(Collectors.toMap(word->word,
                        word->word.length(),
                        (existing,replace)->existing
                        ))
               .entrySet()
               .stream()
               .map(entry->entry.getValue())
               .max(Comparator.naturalOrder()).orElse(-1);
        System.out.println("largestLength "+ largestLength);

        // Approach 2
        Optional<String> maxLengthWord=Arrays.stream(inputSentence.split("\\s+"))
                .max(Comparator.comparing(String::length));
        if(maxLengthWord.isPresent()){
            System.out.println(maxLengthWord.get().length());
        }
        else{
            System.out.println("no word is present");
        }


        String s="garimar";
        String repeatingString=
                "garimar".chars()
                         .mapToObj(ch->String.valueOf((char)ch))
                        .collect(Collectors.groupingBy(ch->ch,LinkedHashMap::new,
                                Collectors.counting()))
           .entrySet().stream()
                        .filter(entry->entry.getValue()>1)
           .map(entry->entry.getKey())
           .findFirst().orElse("");
           System.out.println("repeating character "+repeatingString);

    }
}