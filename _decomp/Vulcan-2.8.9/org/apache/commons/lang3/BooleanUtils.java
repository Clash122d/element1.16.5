// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

import org.apache.commons.lang3.math.NumberUtils;

public class BooleanUtils
{
    public static final String FALSE = "false";
    public static final String NO = "no";
    public static final String OFF = "off";
    public static final String ON = "on";
    public static final String TRUE = "true";
    public static final String YES = "yes";
    
    public static boolean and(final boolean... array) {
        ObjectUtils.requireNonEmpty(array, "array");
        for (int length = array.length, i = 0; i < length; ++i) {
            if (!array[i]) {
                return false;
            }
        }
        return true;
    }
    
    public static Boolean and(final Boolean... array) {
        ObjectUtils.requireNonEmpty(array, "array");
        try {
            return and(ArrayUtils.toPrimitive(array)) ? Boolean.TRUE : Boolean.FALSE;
        }
        catch (final NullPointerException ex) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }
    
    public static Boolean[] booleanValues() {
        return new Boolean[] { Boolean.FALSE, Boolean.TRUE };
    }
    
    public static int compare(final boolean b, final boolean b2) {
        if (b == b2) {
            return 0;
        }
        return b ? 1 : -1;
    }
    
    public static boolean isFalse(final Boolean obj) {
        return Boolean.FALSE.equals(obj);
    }
    
    public static boolean isNotFalse(final Boolean b) {
        return !isFalse(b);
    }
    
    public static boolean isNotTrue(final Boolean b) {
        return !isTrue(b);
    }
    
    public static boolean isTrue(final Boolean obj) {
        return Boolean.TRUE.equals(obj);
    }
    
    public static Boolean negate(final Boolean b) {
        if (b == null) {
            return null;
        }
        return ((boolean)b) ? Boolean.FALSE : Boolean.TRUE;
    }
    
    public static boolean or(final boolean... array) {
        ObjectUtils.requireNonEmpty(array, "array");
        for (int length = array.length, i = 0; i < length; ++i) {
            if (array[i]) {
                return true;
            }
        }
        return false;
    }
    
    public static Boolean or(final Boolean... array) {
        ObjectUtils.requireNonEmpty(array, "array");
        try {
            return or(ArrayUtils.toPrimitive(array)) ? Boolean.TRUE : Boolean.FALSE;
        }
        catch (final NullPointerException ex) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }
    
    public static boolean[] primitiveValues() {
        return new boolean[] { false, true };
    }
    
    public static boolean toBoolean(final Boolean b) {
        return b != null && b;
    }
    
    public static boolean toBoolean(final int n) {
        return n != 0;
    }
    
    public static boolean toBoolean(final int n, final int n2, final int n3) {
        if (n == n2) {
            return true;
        }
        if (n == n3) {
            return false;
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }
    
    public static boolean toBoolean(final Integer n, final Integer obj, final Integer obj2) {
        if (n == null) {
            if (obj == null) {
                return true;
            }
            if (obj2 == null) {
                return false;
            }
        }
        else {
            if (n.equals(obj)) {
                return true;
            }
            if (n.equals(obj2)) {
                return false;
            }
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }
    
    public static boolean toBoolean(final String s) {
        return toBooleanObject(s) == Boolean.TRUE;
    }
    
    public static boolean toBoolean(final String s, final String anObject, final String anObject2) {
        if (s == anObject) {
            return true;
        }
        if (s == anObject2) {
            return false;
        }
        if (s != null) {
            if (s.equals(anObject)) {
                return true;
            }
            if (s.equals(anObject2)) {
                return false;
            }
        }
        throw new IllegalArgumentException("The String did not match either specified value");
    }
    
    public static boolean toBooleanDefaultIfNull(final Boolean b, final boolean b2) {
        if (b == null) {
            return b2;
        }
        return b;
    }
    
    public static Boolean toBooleanObject(final int n) {
        return (n == 0) ? Boolean.FALSE : Boolean.TRUE;
    }
    
    public static Boolean toBooleanObject(final int n, final int n2, final int n3, final int n4) {
        if (n == n2) {
            return Boolean.TRUE;
        }
        if (n == n3) {
            return Boolean.FALSE;
        }
        if (n == n4) {
            return null;
        }
        throw new IllegalArgumentException("The Integer did not match any specified value");
    }
    
    public static Boolean toBooleanObject(final Integer n) {
        if (n == null) {
            return null;
        }
        return (n == 0) ? Boolean.FALSE : Boolean.TRUE;
    }
    
    public static Boolean toBooleanObject(final Integer n, final Integer obj, final Integer obj2, final Integer obj3) {
        if (n == null) {
            if (obj == null) {
                return Boolean.TRUE;
            }
            if (obj2 == null) {
                return Boolean.FALSE;
            }
            if (obj3 == null) {
                return null;
            }
        }
        else {
            if (n.equals(obj)) {
                return Boolean.TRUE;
            }
            if (n.equals(obj2)) {
                return Boolean.FALSE;
            }
            if (n.equals(obj3)) {
                return null;
            }
        }
        throw new IllegalArgumentException("The Integer did not match any specified value");
    }
    
    public static Boolean toBooleanObject(final String s) {
        if (s == "true") {
            return Boolean.TRUE;
        }
        if (s == null) {
            return null;
        }
        switch (s.length()) {
            case 1: {
                final char char1 = s.charAt(0);
                if (char1 == 'y' || char1 == 'Y' || char1 == 't' || char1 == 'T' || char1 == '1') {
                    return Boolean.TRUE;
                }
                if (char1 == 'n' || char1 == 'N' || char1 == 'f' || char1 == 'F' || char1 == '0') {
                    return Boolean.FALSE;
                }
                break;
            }
            case 2: {
                final char char2 = s.charAt(0);
                final char char3 = s.charAt(1);
                if ((char2 == 'o' || char2 == 'O') && (char3 == 'n' || char3 == 'N')) {
                    return Boolean.TRUE;
                }
                if ((char2 == 'n' || char2 == 'N') && (char3 == 'o' || char3 == 'O')) {
                    return Boolean.FALSE;
                }
                break;
            }
            case 3: {
                final char char4 = s.charAt(0);
                final char char5 = s.charAt(1);
                final char char6 = s.charAt(2);
                if ((char4 == 'y' || char4 == 'Y') && (char5 == 'e' || char5 == 'E') && (char6 == 's' || char6 == 'S')) {
                    return Boolean.TRUE;
                }
                if ((char4 == 'o' || char4 == 'O') && (char5 == 'f' || char5 == 'F') && (char6 == 'f' || char6 == 'F')) {
                    return Boolean.FALSE;
                }
                break;
            }
            case 4: {
                final char char7 = s.charAt(0);
                final char char8 = s.charAt(1);
                final char char9 = s.charAt(2);
                final char char10 = s.charAt(3);
                if ((char7 == 't' || char7 == 'T') && (char8 == 'r' || char8 == 'R') && (char9 == 'u' || char9 == 'U') && (char10 == 'e' || char10 == 'E')) {
                    return Boolean.TRUE;
                }
                break;
            }
            case 5: {
                final char char11 = s.charAt(0);
                final char char12 = s.charAt(1);
                final char char13 = s.charAt(2);
                final char char14 = s.charAt(3);
                final char char15 = s.charAt(4);
                if ((char11 == 'f' || char11 == 'F') && (char12 == 'a' || char12 == 'A') && (char13 == 'l' || char13 == 'L') && (char14 == 's' || char14 == 'S') && (char15 == 'e' || char15 == 'E')) {
                    return Boolean.FALSE;
                }
                break;
            }
        }
        return null;
    }
    
    public static Boolean toBooleanObject(final String s, final String anObject, final String anObject2, final String anObject3) {
        if (s == null) {
            if (anObject == null) {
                return Boolean.TRUE;
            }
            if (anObject2 == null) {
                return Boolean.FALSE;
            }
            if (anObject3 == null) {
                return null;
            }
        }
        else {
            if (s.equals(anObject)) {
                return Boolean.TRUE;
            }
            if (s.equals(anObject2)) {
                return Boolean.FALSE;
            }
            if (s.equals(anObject3)) {
                return null;
            }
        }
        throw new IllegalArgumentException("The String did not match any specified value");
    }
    
    public static int toInteger(final boolean b) {
        return b ? 1 : 0;
    }
    
    public static int toInteger(final boolean b, final int n, final int n2) {
        return b ? n : n2;
    }
    
    public static int toInteger(final Boolean b, final int n, final int n2, final int n3) {
        if (b == null) {
            return n3;
        }
        return b ? n : n2;
    }
    
    public static Integer toIntegerObject(final boolean b) {
        return b ? NumberUtils.INTEGER_ONE : NumberUtils.INTEGER_ZERO;
    }
    
    public static Integer toIntegerObject(final boolean b, final Integer n, final Integer n2) {
        return b ? n : n2;
    }
    
    public static Integer toIntegerObject(final Boolean b) {
        if (b == null) {
            return null;
        }
        return b ? NumberUtils.INTEGER_ONE : NumberUtils.INTEGER_ZERO;
    }
    
    public static Integer toIntegerObject(final Boolean b, final Integer n, final Integer n2, final Integer n3) {
        if (b == null) {
            return n3;
        }
        return b ? n : n2;
    }
    
    public static String toString(final boolean b, final String s, final String s2) {
        return b ? s : s2;
    }
    
    public static String toString(final Boolean b, final String s, final String s2, final String s3) {
        if (b == null) {
            return s3;
        }
        return b ? s : s2;
    }
    
    public static String toStringOnOff(final boolean b) {
        return toString(b, "on", "off");
    }
    
    public static String toStringOnOff(final Boolean b) {
        return toString(b, "on", "off", null);
    }
    
    public static String toStringTrueFalse(final boolean b) {
        return toString(b, "true", "false");
    }
    
    public static String toStringTrueFalse(final Boolean b) {
        return toString(b, "true", "false", null);
    }
    
    public static String toStringYesNo(final boolean b) {
        return toString(b, "yes", "no");
    }
    
    public static String toStringYesNo(final Boolean b) {
        return toString(b, "yes", "no", null);
    }
    
    public static boolean xor(final boolean... array) {
        ObjectUtils.requireNonEmpty(array, "array");
        boolean b = false;
        for (int length = array.length, i = 0; i < length; ++i) {
            b ^= array[i];
        }
        return b;
    }
    
    public static Boolean xor(final Boolean... array) {
        ObjectUtils.requireNonEmpty(array, "array");
        try {
            return xor(ArrayUtils.toPrimitive(array)) ? Boolean.TRUE : Boolean.FALSE;
        }
        catch (final NullPointerException ex) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }
}
