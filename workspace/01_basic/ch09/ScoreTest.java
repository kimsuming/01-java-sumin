package ch09;

public class ScoreTest {
    static void main(String[] args){
        int harukor = 100;
        int haruEng = 90;
        int haruMath = 85;

        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        int haruSum = harukor + haruEng + haruMath;
        double haruAvg = haruSum/3.0;
        System.out.println("하루 총점: " + haruSum);
        System.out.println("하루 평균: " + Math.round(haruAvg * 10) / 10);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = namuSum/3.0;
        System.out.println("하루 총점: " + namuSum);
        System.out.println("하루 평균: " + Math.round(namuAvg));

        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum/3 * 2.0;
        System.out.println("전체 평균: " + Math.round(totalAvg));
    }
}
