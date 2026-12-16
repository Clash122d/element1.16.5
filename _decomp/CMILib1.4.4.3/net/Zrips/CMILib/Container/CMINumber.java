// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.text.DecimalFormat;
import java.util.TreeMap;

public class CMINumber
{
    private static final TreeMap<Integer, String> map;
    private static final DecimalFormat dcf;
    
    public static final String toRoman(final int number) {
        final Integer l = CMINumber.map.floorKey(number);
        if (l == null) {
            return String.valueOf(number);
        }
        if (number == l) {
            return CMINumber.map.get(number);
        }
        return CMINumber.map.get(l) + toRoman(number - l);
    }
    
    public static String format2Decimals(final double number) {
        return CMINumber.dcf.format(number);
    }
    
    public static double sum(final double number1, final double number2) {
        return sum(number1, number2, 2);
    }
    
    public static double sum(final double number1, final double number2, final int precision) {
        final double decimals = (int)Math.pow(10.0, precision);
        return ((int)(number1 * decimals) + (int)(number2 * decimals)) / decimals;
    }
    
    public static double clamp(final double number, final double min, final int max) {
        return (number < min) ? min : ((number > max) ? max : number);
    }
    
    public static double clamp(final double number, final double min, final double max) {
        return (number < min) ? min : ((number > max) ? max : number);
    }
    
    public static int clamp(final int number, final int min, final int max) {
        return (number < min) ? min : ((number > max) ? max : number);
    }
    
    public static long clamp(final long number, final long min, final long max) {
        return (number < min) ? min : ((number > max) ? max : number);
    }
    
    public static boolean fractional(final double number) {
        return number != Math.floor(number);
    }
    
    static {
        (map = new TreeMap<Integer, String>()).put(1000, "M");
        CMINumber.map.put(900, "CM");
        CMINumber.map.put(500, "D");
        CMINumber.map.put(400, "CD");
        CMINumber.map.put(100, "C");
        CMINumber.map.put(90, "XC");
        CMINumber.map.put(50, "L");
        CMINumber.map.put(40, "XL");
        CMINumber.map.put(10, "X");
        CMINumber.map.put(9, "IX");
        CMINumber.map.put(5, "V");
        CMINumber.map.put(4, "IV");
        CMINumber.map.put(1, "I");
        dcf = new DecimalFormat("##.##");
    }
}
