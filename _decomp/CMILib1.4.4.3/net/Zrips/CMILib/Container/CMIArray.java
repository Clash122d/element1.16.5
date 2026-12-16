// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.util.Arrays;

public class CMIArray
{
    public static String toString(final String[] args, final String seperator) {
        return toString(args, seperator, null, null);
    }
    
    public static String toString(final String[] args) {
        return toString(args, null, null, null);
    }
    
    public static String toString(final String[] args, final Integer from) {
        return toString(args, null, from, null);
    }
    
    public static String toString(final String[] args, final Integer from, final Integer to) {
        return toString(args, null, from, to);
    }
    
    public static String toString(final String[] args, String seperator, Integer from, Integer to) {
        from = CMIValidate.validate(from, 0);
        to = CMIValidate.validate(to, args.length);
        final StringBuilder msg = new StringBuilder();
        seperator = ((seperator == null) ? " " : seperator);
        for (int i = from; i < to && args.length >= i; ++i) {
            if (!msg.toString().isEmpty()) {
                msg.append(seperator);
            }
            msg.append(args[i]);
        }
        return msg.toString();
    }
    
    public static String[] addFirst(final String[] args, final String value) {
        final String[] newArray = new String[args.length + 1];
        newArray[0] = value;
        System.arraycopy(args, 0, newArray, 1, args.length);
        return newArray;
    }
    
    public static String[] addLast(String[] args, final String value) {
        args = Arrays.copyOf(args, args.length + 1);
        args[args.length - 1] = value;
        return args;
    }
    
    public static String[] removeFirst(final String[] args) {
        if (args.length == 0) {
            return args;
        }
        if (args.length == 1) {
            return new String[0];
        }
        return Arrays.copyOfRange(args, 1, args.length);
    }
    
    public static String[] copyOfRange(final String[] args, final int from, final int to) {
        return Arrays.copyOfRange(args, from, to);
    }
}
