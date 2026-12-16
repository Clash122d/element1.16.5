// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.util;

import lombok.Generated;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;

public final class ListUtils
{
    public static List<String> replaceAll(final List<String> list, final String... values) {
        for (int i = 0; i < list.size(); ++i) {
            int u = 0;
            while (u < values.length) {
                list.set(i, list.get(i).replace(values[u++], values[u++]));
            }
        }
        return colorList(list);
    }
    
    public static List<String> colorList(final List<String> list) {
        list.replaceAll(ColorUtils::color);
        return list;
    }
    
    public static List<String> getList(final String toArray) {
        final List<String> list = Lists.newArrayList();
        list.addAll(Arrays.asList(toArray.split(";")));
        return list;
    }
    
    public static String toList(final List<String> list) {
        final StringBuilder sb = new StringBuilder();
        for (final String arg : list) {
            sb.append(arg).append(";");
        }
        return sb.substring();
    }
    
    @Generated
    private ListUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
