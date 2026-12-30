package ch08;

public class ForSolve {
    public static void main(String[] args){
        // 1~100 합계

        int num = 0;

        for(int i = 1; i <= 100; i ++){
            num += i;
        }
        System.out.println(num);
        // 1~100 홀수 합계

        num = 0;

        for(int i = 1; i <=100; i = i + 2){
            num += i;
        }
        System.out.println(num);

        // 1~100 짝수 합계

        num = 0;

        for(int i = 0; i <= 100; i = i + 2){
            num += i;
        }

        System.out.println(num);
    }
}
