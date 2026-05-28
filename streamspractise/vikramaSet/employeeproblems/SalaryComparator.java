package streamspractise.vikramaSet.employeeproblems;


import java.util.Comparator;

public class SalaryComparator implements Comparator<EmployeeEpam> {

    public int compare(EmployeeEpam e1,EmployeeEpam e2){

         if(Double.compare(e1.getSalary(),e2.getSalary())==0){
             return Integer.compare(e2.getAge(),e1.getAge());
         }
         return Double.compare(e2.getSalary(),e1.getSalary());
    }

}
