// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command.tabcomplete;

import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.List;
import java.util.Collection;

public interface CompletionSupplier
{
    public static final CompletionSupplier EMPTY = partial -> Collections.emptyList();
    
    default CompletionSupplier startsWith(final Collection<String> strings) {
        if (strings.isEmpty()) {
            return CompletionSupplier.EMPTY;
        }
        return partial -> strings.stream().filter((Predicate<? super Object>)startsWithIgnoreCasePredicate(partial)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList());
    }
    
    default Predicate<String> startsWithIgnoreCasePredicate(final String prefix) {
        return string -> string.length() >= prefix.length() && string.regionMatches(true, 0, prefix, 0, prefix.length());
    }
    
    List<String> supplyCompletions(final String p0);
}
