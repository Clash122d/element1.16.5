// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Set;
import java.util.Iterator;
import java.util.Collection;
import java.util.Formatter;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ErrorDetail;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

final class DuplicateMapKeyError<K, V> extends InternalErrorDetail<DuplicateMapKeyError<K, V>>
{
    private final Key<Map<K, V>> mapKey;
    private final Multimap<K, Binding<V>> duplicates;
    
    DuplicateMapKeyError(final Key<Map<K, V>> mapKey, final Multimap<K, Binding<V>> duplicates, final List<Object> sources) {
        super(ErrorId.DUPLICATE_MAP_KEY, getDuplicateKeysMessage(mapKey, duplicates), sources, null);
        this.mapKey = mapKey;
        this.duplicates = duplicates;
    }
    
    @Override
    protected final void formatDetail(final List<ErrorDetail<?>> others, final Formatter formatter) {
        formatter.format("\n%s\n", Messages.bold("Duplicates:"));
        for (final Map.Entry<K, Collection<Binding<V>>> entry : this.duplicates.asMap().entrySet()) {
            formatter.format("  Key: \"%s\"\n", Messages.redBold(entry.getKey().toString()));
            formatter.format("  Bound at:\n", new Object[0]);
            int index = 1;
            for (final Binding<V> binding : entry.getValue()) {
                formatter.format("    %-2s: ", index++);
                new SourceFormatter(binding.getSource(), formatter, true).format();
            }
            formatter.format("\n", new Object[0]);
        }
        formatter.format("%s\n", Messages.bold("MapBinder declared at:"));
        ErrorFormatter.formatSources(this.getSources(), formatter);
    }
    
    @Override
    public DuplicateMapKeyError<K, V> withSources(final List<Object> newSources) {
        return new DuplicateMapKeyError<K, V>(this.mapKey, this.duplicates, newSources);
    }
    
    private static <K, V> String getDuplicateKeysMessage(final Key<Map<K, V>> mapKey, final Multimap<K, Binding<V>> duplicates) {
        final Set<K> duplicateKeys = duplicates.keySet();
        final String mapBinderKey = Messages.convert(mapKey).toString();
        final String firstDuplicateKey = duplicateKeys.iterator().next().toString();
        if (duplicateKeys.size() == 1) {
            return String.format("Duplicate key \"%s\" found in %s.", firstDuplicateKey, mapBinderKey);
        }
        return String.format("\"%s\" and %s other duplicate keys found in %s.", firstDuplicateKey, duplicateKeys.size() - 1, mapBinderKey);
    }
}
