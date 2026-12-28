package ch05;

import java.util.Scanner;

public class ScannerTest {
    public static void main(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("이름 입력: ");
        String name = scanner.nextLine();

        System.out.print("나이 입력: ");
        int age = scanner.nextInt();

        System.out.print("키: ");
        double height = scanner.nextDouble();

        System.out.printf("입력 결과 - 이름: + %s + 나이: + %d + 키: + %.2f", name, age, height);
    }
}
