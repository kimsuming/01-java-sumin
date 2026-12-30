package ch08;

public class WhileSalaryTest {
    public static void main(String[] args1){
     int month = 1;
     int salary = 1;

     while (salary <= 100000000){
         month ++;
         salary = salary * 2;
     }

     System.out.print("급여가 " + salary + "원이 되는 때는 ");
     System.out.print(month + "개월차입니다.");
    }
}
