package ch08;

public class FontSalaryTest {
    public  static  void main(String[] args){
        long salary = 1;

        for (int month = 1; month < 36; month ++){
            System.out.println(month + "월차 월급: " + salary);
            salary *= 2;
        }

        System.out.println("3년째의 월급은 " + salary + "원 입니다.");
    }
}
