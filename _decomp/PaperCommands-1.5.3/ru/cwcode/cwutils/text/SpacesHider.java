// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class SpacesHider
{
    public static String hide(final String original) {
        return original.replace(' ', '_');
    }
    
    public static List<String> hide(final List<String> original) {
        final List<String> list = new ArrayList<String>();
        for (final String s : original) {
            list.add(hide(s));
        }
        return list;
    }
    
    public static String restore(final String withHidedSpaces) {
        return withHidedSpaces.replace('_', ' ');
    }
    
    public static List<String> restore(final List<String> withHidedSpaces) {
        final List<String> list = new ArrayList<String>();
        for (final String s : withHidedSpaces) {
            list.add(restore(s));
        }
        return list;
    }
}
