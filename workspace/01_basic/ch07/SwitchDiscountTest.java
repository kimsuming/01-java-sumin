package ch07;

/*
    회원 등급에 따른 할인 혜택을 적용하는 예제
    A, 골드 등급, 50% 할인
    B, 실버 등급, 30% 할인
    C, 브론즈 등급, 10% 할인
    D, 일반 등급, 할인 없음
*/
public class SwitchDiscountTest {
    public static void main(String[] args){
        int price = 10000;
        char grade = 'C';

        int DiscountRate = 0;
        int lastPrice;

        switch (grade){
            case 'A': DiscountRate = 50; break;
            case 'B': DiscountRate = 30; break;
            case 'C': DiscountRate = 10; break;
        }

        lastPrice = (int) (price * (1 - DiscountRate/100.0));

        System.out.println(lastPrice);
    }
}
