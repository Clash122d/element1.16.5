// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import net.Zrips.CMILib.Colors.CMIChatColor;
import java.util.ListIterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CMIList
{
    public static String listToString(final List<String> ls) {
        return listToString(ls, null);
    }
    
    public static String listToString(final List<String> ls, String spliter) {
        spliter = ((spliter == null) ? " \n" : spliter);
        final StringBuilder s = new StringBuilder();
        for (final String one : ls) {
            if (!s.toString().isEmpty()) {
                s.append(spliter);
            }
            s.append(one);
        }
        return s.toString();
    }
    
    public static List<String> stringToList(final String ls, final String spliter) {
        final List<String> s = new ArrayList<String>();
        if (ls.contains(spliter)) {
            s.addAll(Arrays.asList(ls.split(spliter)));
        }
        else {
            s.add(ls);
        }
        return s;
    }
    
    public static List<String> spreadList(final List<String> ls) {
        final List<String> s = new ArrayList<String>();
        for (int i = 0; i < ls.size(); ++i) {
            if (ls.get(i).contains(" \\n")) {
                s.addAll(Arrays.asList(ls.get(i).split(" \\\\n")));
            }
            else if (ls.get(i).contains(" \n")) {
                s.addAll(Arrays.asList(ls.get(i).split(" \\n")));
            }
            else {
                s.add(ls.get(i));
            }
        }
        return s;
    }
    
    public static void toLowerCase(final List<String> strings) {
        final ListIterator<String> iterator = strings.listIterator();
        while (iterator.hasNext()) {
            iterator.set(iterator.next().toLowerCase());
        }
    }
    
    public static void removeColors(final List<String> strings) {
        final ListIterator<String> iterator = strings.listIterator();
        while (iterator.hasNext()) {
            iterator.set(CMIChatColor.stripColor(iterator.next()));
        }
    }
}
