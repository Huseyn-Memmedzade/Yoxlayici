package map;

public class Main11 {


    public static void main(String[] args) {


        Yoxlayici yoxlayiciImpl = eded -> eded > 0;
        int testEded1 = 10;
        int testEded2 = -5;
        int testEded3 = 0; // Kənar vəziyyəti də yoxlayaq

        System.out.println(testEded1 + " müsbət ədəddir? : " + yoxlayiciImpl.yoxla(testEded1));
        System.out.println(testEded2 + " müsbət ədəddir? : " + yoxlayiciImpl.yoxla(testEded2));
        System.out.println(testEded3 + " müsbət ədəddir? : " + yoxlayiciImpl.yoxla(testEded3));


    }


}
