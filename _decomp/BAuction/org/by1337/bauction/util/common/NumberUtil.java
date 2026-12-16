// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.common;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.text.NumberFormat;

public class NumberUtil
{
    static NumberFormat numberFormat;
    
    public static String format(final double value) {
        return NumberUtil.numberFormat.format(Math.round(value));
    }
    
    public static String formatNumberWithThousandsSeparator(final double raw) {
        return formatNumberWithThousandsSeparator(format(raw));
    }
    
    public static String formatNumberWithThousandsSeparator(final String raw) {
        final StringBuilder formatted = new StringBuilder();
        final String[] parts = raw.split("\\.");
        final String integerPart = parts[0];
        final String decimalPart = (parts.length > 1) ? ("." + parts[1]) : "";
        final char[] integerDigits = integerPart.toCharArray();
        for (int i = integerDigits.length - 1, count = 0; i >= 0; --i, ++count) {
            if (count > 0 && count % 3 == 0) {
                formatted.append(" ");
            }
            formatted.append(integerDigits[i]);
        }
        return String.valueOf(formatted.reverse()) + decimalPart;
    }
    
    public static double trim(final double value) {
        return Double.parseDouble(format(value));
    }
    
    public static long getTime(final String s) {
        StringBuilder number = new StringBuilder();
        StringBuilder type = new StringBuilder();
        long out = 0L;
        final char[] charArray;
        final char[] arr = charArray = s.toCharArray();
        for (final char c : charArray) {
            if (Character.isDigit(c)) {
                if (!type.isEmpty() && !number.isEmpty()) {
                    out += getResult(Integer.parseInt(number.toString()), type.toString());
                    number = new StringBuilder();
                    type = new StringBuilder();
                }
                number.append(c);
            }
            else {
                type.append(c);
            }
        }
        if (!type.isEmpty() && !number.isEmpty()) {
            out += getResult(Integer.parseInt(number.toString()), type.toString());
        }
        return out;
    }
    
    private static long getResult(final int x, final String s) {
        return switch (s) {
            case "s" -> 1000L * x;
            case "m" -> 60000L * x;
            case "h" -> 3600000L * x;
            case "d" -> 86400000L * x;
            case "w" -> 604800000L * x;
            case "mo" -> 2629746000L * x;
            case "y" -> 31556908800L * x;
            default -> 0L;
        };
    }
    
    public static boolean isDouble(final String num) {
        final Pattern pattern = Pattern.compile("(-?\\d+)([.])?(\\d+)?");
        final Matcher matcher = pattern.matcher(num);
        return matcher.find() && matcher.group().equals(num);
    }
    
    public static int tryParse(final String number) {
        try {
            return Integer.parseInt(number);
        }
        catch (final NumberFormatException e) {
            return 0;
        }
    }
    
    public static String getMoneyFormattedString(final int money) {
        return NumberFormat.getInstance(Locale.US).format(money);
    }
    
    static {
        NumberUtil.numberFormat = NumberFormat.getNumberInstance(Locale.US);
    }
}
