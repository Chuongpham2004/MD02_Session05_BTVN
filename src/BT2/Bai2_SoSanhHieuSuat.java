package BT2;

public class Bai2_SoSanhHieuSuat {
    public static void main(String[] args) {
        int loopCount = 1000000; // 1 triệu lần
        long startTime, endTime;

        System.out.println("Bat dau cuoc đua hieu suat voi " + loopCount + " vong lap...");
        System.out.println("Luu y: Voi 1 trieu lan lap, lop String co the mat rat nhieu phut de hoan thanh!\n");

        // --- 1. STRING ---
        System.out.println("Dang chay String... (Vui long doi, se rat lau day!)");
        startTime = System.currentTimeMillis();
        String str = "Hello";
        for (int i = 0; i < loopCount; i++) {
            str += " World";
        }
        endTime = System.currentTimeMillis();
        System.out.println("=> Thoi gian cua String: " + (endTime - startTime) + " ms\n");

        // --- 2. STRINGBUILDER ---
        System.out.println("Dang chay StringBuilder...");
        startTime = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < loopCount; i++) {
            sb.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("=> Thoi gian cua StringBuilder: " + (endTime - startTime) + " ms\n");

        // --- 3. STRINGBUFFER ---
        System.out.println("Dang chay StringBuffer...");
        startTime = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("Hello");
        for (int i = 0; i < loopCount; i++) {
            sbf.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("=> Thoi gian cua StringBuffer: " + (endTime - startTime) + " ms\n");
    }
}
