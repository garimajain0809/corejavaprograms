package streamspractise.regextough;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.util.Map.Entry.comparingByValue;


public class Tough {
    public static void main(String[] args) {


        String str="garimajain";
       Long vowelCount=str.chars()
                .filter(ch->"eiouAEIOU".indexOf(ch)!=-1)
                .count();
        System.out.println("vowelcount  " +vowelCount);

        List<List<String>> list = Arrays.asList(
                Arrays.asList("apple","banana","raj","a"),
                Arrays.asList("grapes","papaya","raju","try"),
                Arrays.asList("vanshika","jain","p","jain","catch","pop","lit")
        );

// find the word which has atleast one vowel and also count the number of vowels in
//  each word


     Map<String,Long>map=list.stream()
                .flatMap(l->l.stream())
                .filter(word->word.matches(".*[aeiouAEIOU].*"))
                .collect(Collectors.toMap(
                        word->word,
                        word-> word.chars()
                                    .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                                    .count(),
                        (oldv,newv)->oldv

                ));
        System.out.println(map);


//        Find the word with maximum vowels


        List<String>input=List.of("appleo","aeiou","aei","yoo","papaoya","bananao","raj","a","grapes","papaoya","raju","try","vanshika","jain","p","jain","catch","pop","lit");
       Map.Entry<String,Long>maxVowelCount=input.stream()
                .collect(
                        Collectors.toMap(
                                word->word,
                                word->word.chars()
                                        .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                                        .count(),
                                (oldv,newv)->oldv,
                                LinkedHashMap::new
                        )
                )
                .entrySet()
                .stream()
                .max(Map.Entry.<String,Long>comparingByValue())
                .orElseThrow();
        System.out.println("word with max vowel count "+maxVowelCount.getKey());



        // find the word which contains vowels
        System.out.println("Printing the words that contains vowels");
        input.stream()
                        .filter(word->word.matches(".*[aeiouAEIUO].*"))
                                .forEach(System.out::println);

        // find the words which contains only vowels

        System.out.println("words that contains only vowels  ");
        input.stream()
           .collect(
Collectors.toMap(
        word->word,
       word->word.chars()
                  .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                     .count(),
        (oldv,newv)->oldv
))
                .entrySet()
                .stream()
                .filter(entry->entry.getKey().length()==entry.getValue())
                .map(entry->entry.getKey())
                .forEach(System.out::println);


        System.out.println("sorting the words based on the number of vowel count in descending order");
        // sort all the words based on the number of vowel count in descending order

        input.stream()
                .collect(
                        Collectors.toMap(
                                word->word,
                                word->word.chars()
                                             .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                                             .count(),
                                (oldv,newv)->oldv
                        )
                )
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())

                .forEach(
                        entry-> System.out.println(entry.getKey()+"  "+entry.getValue())
                );



         // sort the numbers only
         List<String> strArr = Arrays.asList("1,2,3", "3,4,5", "6,abc,7", "8,9,10", "10,2,4");

         strArr.stream()
                 .flatMap(word->
                         Arrays.stream(word.split(","))
                 )
                 .filter(num->num.matches("[0-9]+"))
                 .map(num->Integer.parseInt(num))
                 .sorted(Comparator.reverseOrder())
                 .forEach(System.out::println);



         // group anagrams

            List<String> anagrams = Arrays.asList("listen", "silent", "enlist", "inlets", "google", "gooogle");
            anagrams.stream()
                    .collect(
                            Collectors.groupingBy(
                                    word->word.chars()
                                            .mapToObj(ch->String.valueOf((char)ch))
                                            .sorted()
                                            .collect(Collectors.joining(""))
                            )
                    ).entrySet()
                    .stream()
                    .map(entry->entry.getValue())
                    .toList();


        List<String>anagramList=List.of("joy","tea","ate","eat","ant","tan","you","aeiou");
        Map<Long,List<String>>anagramMap=anagramList.stream().
                collect(
                        Collectors.groupingBy(
                                word->word.chars()
                                        .mapToObj(ch->(char)ch)
                                        .filter(ch->"aeiouAEIOU".indexOf(ch)!=-1)
                                        .count()
                        ));
        System.out.println(anagramMap);


        // reverse the string using stream
        String inputStr="garimajain";
        String reversedStr=inputStr.chars()
                        .mapToObj(ch->String.valueOf((char)ch))
                .collect(
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list1->{
                                    Collections.reverse(list1);
                                    return String.join("",list1);
                                }
                        )
                );
        System.out.println(reversedStr);

        String inputStr2="Java is Simple";

       String reversedString= Arrays.stream(inputStr2.split("\\s+"))
                .collect(
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list1->{
                                    Collections.reverse(list);
                                    return String.join(" ",list1);
                                }
                        )
                );
        System.out.println(reversedString);


        Predicate<Integer> isPrime=(n)->{
            if(n<=2){
                return false;
            }
            return IntStream.rangeClosed(2,(int)Math.sqrt(n))
                    .noneMatch(num->n%num==0);
        };

        List<Integer>list2=List.of(2,3,4,5,6,7,8,9,1,3,2,5,34,1,543,53);

        list2.stream()
                .filter(n->isPrime.test(n))
                .forEach(System.out::println);

    }
}
