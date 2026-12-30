package ch08;

public class ForStarTest {
    static void main(String[] args) {
        //starone();
        //startwo();
        starthree();
    }

    static void starone() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void startwo() {
        for (int i = 0; i < 10; i++) {
            for (int k = 0; k < 10 - i; k++) {
                System.out.print("ㅤ");
            }
            for (int j = 0; j < i * 3 + 1; j++) {

                System.out.print("*");
            }
            System.out.println();
        }
    }


    static void starthree() {
        int num = 5;

        int floor3 = num/3*1;

        for (int i = 0; i < num; i++) {
            for (int k = 0; k < 10 - i + 1; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i * 2 + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
