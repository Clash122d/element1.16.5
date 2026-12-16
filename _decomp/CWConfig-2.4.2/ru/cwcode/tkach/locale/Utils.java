// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;

public class Utils
{
    @NotNull
    private static List<String> collectionToStringCollection(final Collection<?> collection) {
        final List<String> list = new ArrayList<String>();
        for (final Object o : collection) {
            list.add(o.toString());
        }
        return list;
    }
    
    public static List<String> replaceMultilinePlaceholders(final List<String> original, final Placeholders placeholders) {
        List<String> copyIfNecessary = null;
        for (Map.Entry<String, Object> entry : placeholders.getRaw().entrySet()) {
            if (!(entry.getValue() instanceof Collection)) {
                continue;
            }
            final int index = original.indexOf("<" + (String)entry.getKey());
            if (index == -1) {
                continue;
            }
            if (copyIfNecessary == null) {
                copyIfNecessary = new ArrayList<String>(original);
            }
            copyIfNecessary.remove(index);
            copyIfNecessary.addAll(index, collectionToStringCollection(entry.getValue()));
        }
        return (copyIfNecessary == null) ? original : copyIfNecessary;
    }
}
