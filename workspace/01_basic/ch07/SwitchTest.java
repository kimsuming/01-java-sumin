package ch07;


public class SwitchTest {
    public static void main(String[] args){
        int month = 9;

        /*    기존 if-else 문

        if(month == 2){
            System.out.println(month + "월의 마지막 날은 28일 입니다.");
        }else if(month == 4 || month == 6 || month == 9 || month == 11){
            System.out.println(month + "월의 마지막 날은 30일 입니다.");
        }else{
            System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }
         */

        switch (month) {
            case 2: {
                System.out.println(month + "월의 마지막 날은 28일 입니다.");
                break;
            }
            case 4, 6, 9, 11: {
                System.out.println(month + "월의 마지막 날은 30일 입니다.");
                break;
            }
            default: System.out.println(month + "월의 마지막 날은 31일 입니다.");
        }
    }
}