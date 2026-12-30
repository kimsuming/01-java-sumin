package ch08;

// 6 나올 때까지 주사위 던져보기
public class WhileDiceTest {
    public static void main(String[] args){
        int num = 0;
        int count = 0;

        while (num != 6){
            num = (int)(Math.random() * 6) + 1;
            count ++;
        }
        System.out.println(count + "번 던졌습니다.");
    }
}
