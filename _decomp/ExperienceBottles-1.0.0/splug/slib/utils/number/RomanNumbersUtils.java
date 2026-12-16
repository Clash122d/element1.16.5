// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.number;

import java.util.HashMap;
import lombok.Generated;
import java.util.Map;

public final class RomanNumbersUtils
{
    private static final String[] thousands;
    private static final String[] hundreds;
    private static final String[] tens;
    private static final String[] units;
    private static final Map<Character, Integer> romanToIntMap;
    
    public static int toInt(final String s) {
        int result = 0;
        for (int i = 0; i < s.length(); ++i) {
            final int current = RomanNumbersUtils.romanToIntMap.getOrDefault(s.charAt(i), 0);
            final int next = (i < s.length() - 1) ? RomanNumbersUtils.romanToIntMap.getOrDefault(s.charAt(i + 1), 0) : 0;
            if (current < next) {
                result -= current;
            }
            else {
                result += current;
            }
        }
        return result;
    }
    
    public static String toRoman(final int number) {
        if (number <= 0 || number > 3999) {
            throw new IllegalArgumentException("\u0427\u0438\u0441\u043b\u043e \u0434\u043e\u043b\u0436\u043d\u043e \u0431\u044b\u0442\u044c \u0432 \u0434\u0438\u0430\u043f\u0430\u0437\u043e\u043d\u0435 \u043e\u0442 1 \u0434\u043e 3999");
        }
        return RomanNumbersUtils.thousands[number / 1000] + RomanNumbersUtils.hundreds[number % 1000 / 100] + RomanNumbersUtils.tens[number % 100 / 10] + RomanNumbersUtils.units[number % 10];
    }
    
    @Generated
    private RomanNumbersUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        thousands = new String[] { "", "M", "MM", "MMM" };
        hundreds = new String[] { "", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM" };
        tens = new String[] { "", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC" };
        units = new String[] { "", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX" };
        romanToIntMap = new HashMap<Character, Integer>((Map<? extends Character, ? extends Integer>)Map.of('I', 1, 'V', 5, 'X', 10, 'L', 50, 'C', 100, 'D', 500, 'M', 1000));
    }
}
