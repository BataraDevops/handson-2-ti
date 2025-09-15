package Task3;

import java.sql.SQLOutput;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // TODO: Eksperimen dengan kasus-kasus berikut:
        // - Convert long ke int dengan nilai besar
        long valueLong = 2_147_483_648L;
        int valueInt = (int) valueLong;
        System.out.println("Convert long to int :");
        System.out.println("long = " + valueLong + " menjadi "+ "int = "+ valueInt );
        // - Convert float ke int
        float valueFloat = 34.56f;
        int valueInt2 = (int) valueFloat;
        System.out.println("Convert float to int :");
        System.out.println("float = " + valueFloat + " menjadi "+ "int = "+ valueInt2);
        // - Convert double ke float
        double valueDouble = 123.45;
        float valueFloat2 = (float) valueDouble;
        System.out.println("Convert double to float :");
        System.out.println("double = " + valueDouble + " menjadi "+ "float = "+ valueFloat2);
        // Analisis kapan terjadi data loss dan kapan tidak
    }
}

