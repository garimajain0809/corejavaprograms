package streamspractise.vikramaSet.employeeproblems;

import solidprinciples.liskovsubstitution.employee.badsolution.Employee;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class EmployeeMain {

    public static void main(String[] args) {
        List<EmployeeEpam> employeeList = new ArrayList<EmployeeEpam>();

        employeeList.add(new EmployeeEpam(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new EmployeeEpam(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new EmployeeEpam(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new EmployeeEpam(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new EmployeeEpam(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new EmployeeEpam(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new EmployeeEpam(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new EmployeeEpam(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new EmployeeEpam(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new EmployeeEpam(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new EmployeeEpam(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new EmployeeEpam(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new EmployeeEpam(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new EmployeeEpam(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new EmployeeEpam(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new EmployeeEpam(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new EmployeeEpam(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

        // how many male aand female are there in organization

       Map<String,Long> map=employeeList.stream()
                .collect(Collectors.groupingBy(
                        EmployeeEpam::getGender,
                        Collectors.counting()
                ));
        System.out.println(map);

        // print name of all departments in organization
      List<String>departments=employeeList.stream()
                .map(EmployeeEpam::getDepartment)
                .distinct()
                .toList();
        System.out.println(departments);

        // arrange all employee name from highest to lowest salary

        employeeList.stream()
                .sorted(Comparator.comparingDouble(EmployeeEpam::getSalary).reversed())
                .forEach(System.out::println);

       Collections.sort(employeeList,new SalaryComparator());
         System.out.println(employeeList);


         // find average age of male and female

        Map<String,Double>averageAge=employeeList.stream()
                .collect(

                        Collectors.groupingBy(EmployeeEpam::getGender,
                                Collectors.averagingDouble(EmployeeEpam::getAge)
                                )
                );
        System.out.println(averageAge);

        // highest paid employee in organization
        Double highestSalary=employeeList.stream()
                .max(Comparator.comparingDouble(EmployeeEpam::getSalary))
                .map(EmployeeEpam::getSalary)
                .orElseThrow(()->new RuntimeException("No employee found"));

        employeeList.stream()
                .filter(employee->employee.getSalary()==highestSalary)
                .forEach(System.out::println);

//        Get the details of youngest male employee in the product development department?

        employeeList.stream()
                .filter(
                        emp->"product development".equalsIgnoreCase(emp.getDepartment()) &&
                        emp.getGender().equalsIgnoreCase("male")
                        )
                .min(Comparator.comparingInt(EmployeeEpam::getAge))
                .orElseThrow(()->new RuntimeException("no employee found"));

//        What is the average salary of each department?

       Map.Entry<String,Double>maxAvgSalary=employeeList.stream()
                .collect(Collectors.groupingBy(EmployeeEpam::getDepartment,
                        Collectors.averagingDouble(EmployeeEpam::getSalary)
                        ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow(()->new RuntimeException("No department found with salary"));

        System.out.println(maxAvgSalary);

        String input="Java is a programming language. Java is versatile and widely used.";
        input.chars()
                .mapToObj(ch->(char)ch)
                .filter(ch->ch!=' ' && ch!='.')
                .collect(Collectors.groupingBy(ch->ch,Collectors.counting()));

//        How many male and female employees are there in the sales and marketing team?

      Map<String,Long>counting=  employeeList.stream()
                .filter(
                       emp->emp.getDepartment().equalsIgnoreCase("sales and marketing")
                 )
                .collect(Collectors.groupingBy(EmployeeEpam::getGender,Collectors.counting()));
        System.out.println(counting);

        employeeList.stream()
                .sorted(Comparator.comparing
                                (EmployeeEpam::getSalary,Comparator.nullsFirst(Double::compare))
                        .thenComparing(EmployeeEpam::getAge)
                ).forEach(System.out::println);

        employeeList.stream().
                 sorted(Comparator.comparingInt(EmployeeEpam::getAge).reversed())
            
                .toList();
        ;

    }

}
