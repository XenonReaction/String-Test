package utils;

public class StringUtils {

    private StringUtils() {}

    // -------------- Create Same object over and over again ----------------- //

    public static long timeRepeatStringCreation(int num) {
        long start = System.nanoTime();

        for(int i=0; i<num; i++) {
            String s = "Hello";
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static long timeRepeatStringBuilderCreation(int num) {
        long start = System.nanoTime();

        for(int i=0; i<num; i++) {
            StringBuilder s = new StringBuilder("Hello");
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static long timeRepeatStringBufferCreation(int num) {
        long start = System.nanoTime();

        for(int i=0; i<num; i++) {
            StringBuffer s = new StringBuffer("Hello");
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static void compareRepeatCreation(int num) {
        long stringTime = timeRepeatStringCreation(num);
        long stringBuilderTime = timeRepeatStringBuilderCreation(num);
        long stringBufferTime = timeRepeatStringBufferCreation(num);

        System.out.println("Test:\t\t\tREPEAT CREATION");
        System.out.println("String:\t\t\t" + stringTime);
        System.out.println("StringBuilder:\t" + stringBuilderTime);
        System.out.println("StringBuffer:\t" + stringBufferTime);

    }

// -------------- Concatenation ----------------- //

    public static long timeStringConcatenation(int num) {
        long start = System.nanoTime();

        String s = "";

        for(int i=0; i<num; i++) {
            s = s+i;
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static long timeStringBuilderConcatenation(int num) {
        long start = System.nanoTime();

        StringBuilder s = new StringBuilder();

        for(int i=0; i<num; i++) {
            s.append(i);
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static long timeStringBufferConcatenation(int num) {
        long start = System.nanoTime();

        StringBuffer s = new StringBuffer();

        for(int i=0; i<num; i++) {
            s.append(i);
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static void compareConcatenation(int num) {
        long stringTime = timeStringConcatenation(num);
        long stringBuilderTime = timeStringBuilderConcatenation(num);
        long stringBufferTime = timeStringBufferConcatenation(num);

        System.out.println("Test:\t\t\tCONCATENATION");
        System.out.println("String:\t\t\t" + stringTime);
        System.out.println("StringBuilder:\t" + stringBuilderTime);
        System.out.println("StringBuffer:\t" + stringBufferTime);

    }// -------------- Create unique objects ----------------- //

    public static long timeUniqueStringCreation(int num) {
        long start = System.nanoTime();

        for(int i=0; i<num; i++) {
            String s = "Hello " + i;
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static long timeUniqueStringBuilderCreation(int num) {
        long start = System.nanoTime();

        for(int i=0; i<num; i++) {
            StringBuilder s = new StringBuilder("Hello " + i);
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static long timeUniqueStringBufferCreation(int num) {
        long start = System.nanoTime();

        for(int i=0; i<num; i++) {
            StringBuffer s = new StringBuffer("Hello " + i);
        }

        long end = System.nanoTime();

        return end-start;
    }

    public static void compareUniqueCreation(int num) {
        long stringTime = timeUniqueStringCreation(num);
        long stringBuilderTime = timeUniqueStringBuilderCreation(num);
        long stringBufferTime = timeUniqueStringBufferCreation(num);

        System.out.println("Test:\t\t\tUNIQUE CREATION");
        System.out.println("String:\t\t\t" + stringTime);
        System.out.println("StringBuilder:\t" + stringBuilderTime);
        System.out.println("StringBuffer:\t" + stringBufferTime);

    }

    // ------------- Run All Tests -------------------- //

    public static void runAllTests(int num) {
        compareRepeatCreation(num);
        System.out.println();
        compareUniqueCreation(num);
        System.out.println();
        compareConcatenation(num);
    }

}
