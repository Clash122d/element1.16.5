// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Collection;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import java.util.Set;

public interface CaseInsensitiveSet extends Set<CaseInsensitiveString>
{
    default boolean add(@NotNull final String element) {
        return this.add(new CaseInsensitiveString(element));
    }
    
    default boolean remove(@NotNull final String element) {
        return this.remove(new CaseInsensitiveString(element));
    }
    
    default boolean contains(@NotNull final String element) {
        return this.contains(new CaseInsensitiveString(element));
    }
    
    default void addAll(@NotNull final String... elements) {
        this.addAllString(Arrays.asList(elements));
    }
    
    default void addAllString(@NotNull final Collection<? extends String> collection) {
        final Collection<CaseInsensitiveString> caseInsensitiveStrings = new LinkedList<CaseInsensitiveString>();
        for (final String element : collection) {
            caseInsensitiveStrings.add(new CaseInsensitiveString(element));
        }
        this.addAll(caseInsensitiveStrings);
    }
}
