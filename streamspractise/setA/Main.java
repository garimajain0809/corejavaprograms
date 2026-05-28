package streamspractise.setA;
import java.util.stream.*;
import java.util.*;
class Main{

    public static  void main(String args[]){
        List<String>l1=List.of("garima","riya","garima");
        List<String>l2=List.of("pooja","pooja","pooja");
        WebPage w1=new WebPage(l1,"garima");
        WebPage w2=new WebPage(l2,"pooja");
        List<WebPage>listOfWebPage=new ArrayList<>();
        listOfWebPage.add(w1);
        listOfWebPage.add(w2);

        listOfWebPage.stream()
                .collect(Collectors.toMap(
                        webpage->webpage,
                        webpage->{
                            return webpage.list.stream()
                                    .filter(l->l.equals(webpage.searchTerm))
                                    .count();
                        }
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<WebPage,Long>comparingByValue().reversed())
                .map(webpage->webpage.getKey())
                .forEach(m->System.out.println(m.list));







        // top three frequent occuring character
        String Input = "find the top three frequently occurring characters";
        Input.chars()
                .mapToObj(ch->(char)ch)
                .filter(ch->ch!=' ')
                .collect(Collectors.groupingBy(ch->ch,Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Character,Long>comparingByValue().reversed())
                .limit(3)
                .map(entry->entry.getKey())
                .forEach(ch->System.out.println(ch));
    }
}

class WebPage{
    public List<String>list;
    public String searchTerm;
    public WebPage(List<String>list,String searchTerm){
        this.searchTerm=searchTerm;
        this.list=list;
    }
}



