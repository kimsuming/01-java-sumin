package ch07;

public class SwitchQuiz {
    static void main(){
        String role = "ADMIN";


        if (role == "ADMIN") System.out.println("관리자 권한");
        else if (role == "USER") System.out.println("일반 사용자");
        else System.out.println("권한 없음");

        String day = "SUN";


        switch (role){
            case "ADMIN": System.out.println("관리자 권한");
            case "USER": System.out.println("일반 사용자");
            default: System.out.println("권한 없음");
        }

        //  ————————————————————————————————————————————————

        if (day == "SUN" || day == "SAT") System.out.println("주말");
        else if (day == "MON" || day == "THE" ||day == "WED" ||day == "THU" ||day == "FRI") System.out.println("평일");
        else System.out.println("알 수 없음");

        switch (day){
            case "SUN", "SAT": System.out.println("주말"); break;
            case "THU", "MON", "TUE", "WED", "FRI": System.out.println("평일"); break;
            default: System.out.println("알 수 없음");
        }

        //  ————————————————————————————————————————————————

        int number = 2;

        if (number == 1) System.out.println("하나");
        else if (number == 2) System.out.println("둘");
        else System.out.println("기타");

        switch (number){
            case 1: System.out.println("하나"); break;
            case 2: System.out.println("둘"); break;
            default: System.out.println("기타");
        }
    }
}
