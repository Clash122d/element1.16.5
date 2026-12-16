// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.utils;

import java.util.Objects;
import java.util.ArrayList;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.List;

public final class CollectionUtils
{
    private CollectionUtils() {
    }
    
    @NotNull
    public static <T> List<T> getRange(@NotNull final List<T> list, final int start) {
        if (start >= list.size()) {
            return new ArrayList<T>();
        }
        return list.subList(start, list.size());
    }
    
    @NotNull
    public static <T> List<T> filterCommonStart(@NotNull final List<T> list1, @NotNull final List<T> list2) {
        final List<T> commonStart = new ArrayList<T>();
        for (int minSize = Math.min(list1.size(), list2.size()), i = 0; i < minSize && Objects.equals(list1.get(i), list2.get(i)); ++i) {
            commonStart.add(list1.get(i));
        }
        return commonStart;
    }
}
