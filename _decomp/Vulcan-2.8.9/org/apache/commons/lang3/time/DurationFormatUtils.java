// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.time;

import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Date;
import java.util.Calendar;
import java.util.TimeZone;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

public class DurationFormatUtils
{
    public static final String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'";
    static final String y = "y";
    static final String M = "M";
    static final String d = "d";
    static final String H = "H";
    static final String m = "m";
    static final String s = "s";
    static final String S = "S";
    
    public static String formatDurationHMS(final long n) {
        return formatDuration(n, "HH:mm:ss.SSS");
    }
    
    public static String formatDurationISO(final long n) {
        return formatDuration(n, "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'", false);
    }
    
    public static String formatDuration(final long n, final String s) {
        return formatDuration(n, s, true);
    }
    
    public static String formatDuration(final long n, final String s, final boolean b) {
        Validate.inclusiveBetween(0L, Long.MAX_VALUE, n, "durationMillis must not be negative");
        final Token[] lexx = lexx(s);
        long n2 = 0L;
        long n3 = 0L;
        long n4 = 0L;
        long n5 = 0L;
        long n6 = n;
        if (Token.containsTokenWithValue(lexx, "d")) {
            n2 = n6 / 86400000L;
            n6 -= n2 * 86400000L;
        }
        if (Token.containsTokenWithValue(lexx, "H")) {
            n3 = n6 / 3600000L;
            n6 -= n3 * 3600000L;
        }
        if (Token.containsTokenWithValue(lexx, "m")) {
            n4 = n6 / 60000L;
            n6 -= n4 * 60000L;
        }
        if (Token.containsTokenWithValue(lexx, "s")) {
            n5 = n6 / 1000L;
            n6 -= n5 * 1000L;
        }
        return format(lexx, 0L, 0L, n2, n3, n4, n5, n6, b);
    }
    
    public static String formatDurationWords(final long n, final boolean b, final boolean b2) {
        String s = formatDuration(n, "d' days 'H' hours 'm' minutes 's' seconds'");
        if (b) {
            s = " " + s;
            final String replaceOnce = StringUtils.replaceOnce(s, " 0 days", "");
            if (replaceOnce.length() != s.length()) {
                s = replaceOnce;
                final String replaceOnce2 = StringUtils.replaceOnce(s, " 0 hours", "");
                if (replaceOnce2.length() != s.length()) {
                    final String s2 = s = StringUtils.replaceOnce(replaceOnce2, " 0 minutes", "");
                    if (s2.length() != s.length()) {
                        s = StringUtils.replaceOnce(s2, " 0 seconds", "");
                    }
                }
            }
            if (!s.isEmpty()) {
                s = s.substring(1);
            }
        }
        if (b2) {
            final String replaceOnce3 = StringUtils.replaceOnce(s, " 0 seconds", "");
            if (replaceOnce3.length() != s.length()) {
                s = replaceOnce3;
                final String replaceOnce4 = StringUtils.replaceOnce(s, " 0 minutes", "");
                if (replaceOnce4.length() != s.length()) {
                    s = replaceOnce4;
                    final String replaceOnce5 = StringUtils.replaceOnce(s, " 0 hours", "");
                    if (replaceOnce5.length() != s.length()) {
                        s = StringUtils.replaceOnce(replaceOnce5, " 0 days", "");
                    }
                }
            }
        }
        return StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(" " + s, " 1 seconds", " 1 second"), " 1 minutes", " 1 minute"), " 1 hours", " 1 hour"), " 1 days", " 1 day").trim();
    }
    
    public static String formatPeriodISO(final long n, final long n2) {
        return formatPeriod(n, n2, "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'", false, TimeZone.getDefault());
    }
    
    public static String formatPeriod(final long n, final long n2, final String s) {
        return formatPeriod(n, n2, s, true, TimeZone.getDefault());
    }
    
    public static String formatPeriod(final long date, final long date2, final String s, final boolean b, final TimeZone timeZone) {
        Validate.isTrue(date <= date2, "startMillis must not be greater than endMillis", new Object[0]);
        final Token[] lexx = lexx(s);
        final Calendar instance = Calendar.getInstance(timeZone);
        instance.setTime(new Date(date));
        final Calendar instance2 = Calendar.getInstance(timeZone);
        instance2.setTime(new Date(date2));
        int i = instance2.get(14) - instance.get(14);
        int j = instance2.get(13) - instance.get(13);
        int k = instance2.get(12) - instance.get(12);
        int l = instance2.get(11) - instance.get(11);
        int n = instance2.get(5) - instance.get(5);
        int n2 = instance2.get(2) - instance.get(2);
        int n3 = instance2.get(1) - instance.get(1);
        while (i < 0) {
            i += 1000;
            --j;
        }
        while (j < 0) {
            j += 60;
            --k;
        }
        while (k < 0) {
            k += 60;
            --l;
        }
        while (l < 0) {
            l += 24;
            --n;
        }
        if (Token.containsTokenWithValue(lexx, "M")) {
            while (n < 0) {
                n += instance.getActualMaximum(5);
                --n2;
                instance.add(2, 1);
            }
            while (n2 < 0) {
                n2 += 12;
                --n3;
            }
            if (!Token.containsTokenWithValue(lexx, "y") && n3 != 0) {
                while (n3 != 0) {
                    n2 += 12 * n3;
                    n3 = 0;
                }
            }
        }
        else {
            if (!Token.containsTokenWithValue(lexx, "y")) {
                int value = instance2.get(1);
                if (n2 < 0) {
                    --value;
                }
                while (instance.get(1) != value) {
                    int n4 = n + (instance.getActualMaximum(6) - instance.get(6));
                    if (instance instanceof GregorianCalendar && instance.get(2) == 1 && instance.get(5) == 29) {
                        ++n4;
                    }
                    instance.add(1, 1);
                    n = n4 + instance.get(6);
                }
                n3 = 0;
            }
            while (instance.get(2) != instance2.get(2)) {
                n += instance.getActualMaximum(5);
                instance.add(2, 1);
            }
            n2 = 0;
            while (n < 0) {
                n += instance.getActualMaximum(5);
                --n2;
                instance.add(2, 1);
            }
        }
        if (!Token.containsTokenWithValue(lexx, "d")) {
            l += 24 * n;
            n = 0;
        }
        if (!Token.containsTokenWithValue(lexx, "H")) {
            k += 60 * l;
            l = 0;
        }
        if (!Token.containsTokenWithValue(lexx, "m")) {
            j += 60 * k;
            k = 0;
        }
        if (!Token.containsTokenWithValue(lexx, "s")) {
            i += 1000 * j;
            j = 0;
        }
        return format(lexx, n3, n2, n, l, k, j, i, b);
    }
    
    static String format(final Token[] array, final long n, final long n2, final long n3, final long n4, final long n5, final long n6, final long n7, final boolean b) {
        final StringBuilder sb = new StringBuilder();
        int n8 = 0;
        for (final Token token : array) {
            final Object value = token.getValue();
            final int count = token.getCount();
            if (value instanceof StringBuilder) {
                sb.append(value.toString());
            }
            else if (value.equals("y")) {
                sb.append(paddedValue(n, b, count));
                n8 = 0;
            }
            else if (value.equals("M")) {
                sb.append(paddedValue(n2, b, count));
                n8 = 0;
            }
            else if (value.equals("d")) {
                sb.append(paddedValue(n3, b, count));
                n8 = 0;
            }
            else if (value.equals("H")) {
                sb.append(paddedValue(n4, b, count));
                n8 = 0;
            }
            else if (value.equals("m")) {
                sb.append(paddedValue(n5, b, count));
                n8 = 0;
            }
            else if (value.equals("s")) {
                sb.append(paddedValue(n6, b, count));
                n8 = 1;
            }
            else if (value.equals("S")) {
                if (n8 != 0) {
                    sb.append(paddedValue(n7, true, b ? Math.max(3, count) : 3));
                }
                else {
                    sb.append(paddedValue(n7, b, count));
                }
                n8 = 0;
            }
        }
        return sb.toString();
    }
    
    private static String paddedValue(final long i, final boolean b, final int n) {
        final String string = Long.toString(i);
        return b ? StringUtils.leftPad(string, n, '0') : string;
    }
    
    static Token[] lexx(final String str) {
        final ArrayList list = new ArrayList(str.length());
        int n = 0;
        StringBuilder sb = null;
        Token token = null;
        for (int i = 0; i < str.length(); ++i) {
            final char char1 = str.charAt(i);
            if (n != 0 && char1 != '\'') {
                sb.append(char1);
            }
            else {
                Object obj = null;
                switch (char1) {
                    case '\'': {
                        if (n != 0) {
                            sb = null;
                            n = 0;
                            break;
                        }
                        sb = new StringBuilder();
                        list.add(new Token(sb));
                        n = 1;
                        break;
                    }
                    case 'y': {
                        obj = "y";
                        break;
                    }
                    case 'M': {
                        obj = "M";
                        break;
                    }
                    case 'd': {
                        obj = "d";
                        break;
                    }
                    case 'H': {
                        obj = "H";
                        break;
                    }
                    case 'm': {
                        obj = "m";
                        break;
                    }
                    case 's': {
                        obj = "s";
                        break;
                    }
                    case 'S': {
                        obj = "S";
                        break;
                    }
                    default: {
                        if (sb == null) {
                            sb = new StringBuilder();
                            list.add(new Token(sb));
                        }
                        sb.append(char1);
                        break;
                    }
                }
                if (obj != null) {
                    if (token != null && token.getValue().equals(obj)) {
                        token.increment();
                    }
                    else {
                        final Token e = new Token(obj);
                        list.add(e);
                        token = e;
                    }
                    sb = null;
                }
            }
        }
        if (n != 0) {
            throw new IllegalArgumentException("Unmatched quote in format: " + str);
        }
        return list.toArray(Token.EMPTY_ARRAY);
    }
    
    static class Token
    {
        private static final Token[] EMPTY_ARRAY;
        private final Object value;
        private int count;
        
        static boolean containsTokenWithValue(final Token[] array, final Object o) {
            for (int length = array.length, i = 0; i < length; ++i) {
                if (array[i].getValue() == o) {
                    return true;
                }
            }
            return false;
        }
        
        Token(final Object value) {
            this.value = value;
            this.count = 1;
        }
        
        Token(final Object value, final int count) {
            this.value = value;
            this.count = count;
        }
        
        void increment() {
            ++this.count;
        }
        
        int getCount() {
            return this.count;
        }
        
        Object getValue() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof Token)) {
                return false;
            }
            final Token token = (Token)o;
            if (this.value.getClass() != token.value.getClass()) {
                return false;
            }
            if (this.count != token.count) {
                return false;
            }
            if (this.value instanceof StringBuilder) {
                return this.value.toString().equals(token.value.toString());
            }
            if (this.value instanceof Number) {
                return this.value.equals(token.value);
            }
            return this.value == token.value;
        }
        
        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
        
        @Override
        public String toString() {
            return StringUtils.repeat(this.value.toString(), this.count);
        }
        
        static {
            EMPTY_ARRAY = new Token[0];
        }
    }
}
