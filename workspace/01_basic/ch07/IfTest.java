package ch07;

import java.util.Scanner;

public class IfTest {
    public static void main(String[] args){
        //입력한 숫자가 3의 배수일 경우 "3의 배수입니다."를 출력하고
        // 3의 배수가 아닐 경우 홀수, 짝수 여부를 출력한다.

        System.out.print("숫자를 입력하세요: ");

        Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();

        if (num % 3 == 0){
            System.out.println(num + "은(는) 3의 배수입니다.");
        }
        else if (num % 2 == 0){
            System.out.println(num + "은(는) 짝수입니다.");
        }
        else System.out.println(num + "은(는) 홀수입니다.");

        scanner.close();
    }
}
