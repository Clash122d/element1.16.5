// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.command;

import java.util.Arrays;

public class CommandHelper
{
    public static String[] getArgsFromIndex(final String[] args, final int fromIndex) {
        return Arrays.copyOfRange(args, fromIndex, args.length);
    }
    
    public static String joinArgsFromIndex(final String[] args, final int fromIndex) {
        return String.join(" ", (CharSequence[])getArgsFromIndex(args, fromIndex));
    }
}
