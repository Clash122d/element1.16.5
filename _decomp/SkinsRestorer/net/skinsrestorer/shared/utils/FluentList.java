// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class FluentList
{
    @SafeVarargs
    public static <T> List<T> of(final T... elements) {
        final List<T> list = new ArrayList<T>();
        Collections.addAll(list, elements);
        return Collections.unmodifiableList((List<? extends T>)list);
    }
}
