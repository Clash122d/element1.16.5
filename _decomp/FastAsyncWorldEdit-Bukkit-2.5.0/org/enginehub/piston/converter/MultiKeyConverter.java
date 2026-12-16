// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import com.google.auto.value.AutoValue;
import java.util.stream.Stream;
import java.util.List;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.stream.Collector;
import org.enginehub.piston.util.ComponentHelper;
import org.enginehub.piston.config.ColorConfig;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import java.util.Comparator;
import com.google.common.collect.ImmutableSortedMap;
import java.util.Iterator;
import com.google.common.collect.ImmutableSetMultimap;
import java.util.Set;
import java.util.function.Function;
import java.util.Collection;
import com.google.common.collect.SetMultimap;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.sk89q.worldedit.util.formatting.text.Component;

public class MultiKeyConverter<E> implements ArgumentConverter<E>
{
    private final Component choices;
    private final ImmutableSet<String> primaryKeys;
    private final ImmutableMap<String, E> map;
    @Nullable
    private final E unknownValue;
    private final UnaryOperator<String> errorMessage;
    
    public static <E> Builder<E> builder(final SetMultimap<E, String> items) {
        return new AutoValue_MultiKeyConverter_Arguments.Builder<E>().errorMessage(arg -> "Not a valid argument: " + arg).items(items);
    }
    
    public static <E> Builder<E> builder(final Collection<E> items, final Function<E, Set<String>> lookupKeys) {
        final ImmutableSetMultimap.Builder<E, String> map = (ImmutableSetMultimap.Builder<E, String>)ImmutableSetMultimap.builder();
        for (final E item : items) {
            map.putAll((Object)item, (Iterable)lookupKeys.apply(item));
        }
        return builder((com.google.common.collect.SetMultimap<E, String>)map.build());
    }
    
    public static <E> MultiKeyConverter<E> from(final SetMultimap<E, String> items) {
        return from(items, (E)null);
    }
    
    public static <E> MultiKeyConverter<E> from(final Collection<E> items, final Function<E, Set<String>> lookupKeys) {
        return from(items, lookupKeys, (E)null);
    }
    
    public static <E> MultiKeyConverter<E> from(final SetMultimap<E, String> items, @Nullable final E unknownValue) {
        return builder(items).unknownValue(unknownValue).build();
    }
    
    public static <E> MultiKeyConverter<E> from(final Collection<E> items, final Function<E, Set<String>> lookupKeys, @Nullable final E unknownValue) {
        return builder(items, lookupKeys).unknownValue(unknownValue).build();
    }
    
    private MultiKeyConverter(final Arguments<E> arguments) {
        final ImmutableSortedMap.Builder<String, E> map = (ImmutableSortedMap.Builder<String, E>)ImmutableSortedMap.orderedBy((Comparator)String.CASE_INSENSITIVE_ORDER);
        final ImmutableSet.Builder<String> primaryKeysBuilder = (ImmutableSet.Builder<String>)ImmutableSet.builder();
        Maps.filterKeys(Multimaps.asMap((SetMultimap)arguments.items()), k -> k != arguments.unknownValue()).forEach((item, keys) -> {
            Preconditions.checkState(keys.size() > 0, "No lookup keys for value %s", item);
            primaryKeysBuilder.add(keys.iterator().next());
            keys.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String key = iterator.next();
                map.put((Object)key, item);
            }
            return;
        });
        this.primaryKeys = (ImmutableSet<String>)primaryKeysBuilder.build();
        this.choices = this.primaryKeys.stream().map(ColorConfig.mainText()::wrap).collect((Collector<? super Object, ?, Component>)ComponentHelper.joiningWithBar());
        this.map = (ImmutableMap<String, E>)map.build();
        this.unknownValue = arguments.unknownValue();
        this.errorMessage = arguments.errorMessage();
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return this.choices;
    }
    
    @Override
    public List<String> getSuggestions(final String input, final InjectedValueAccess context) {
        return SuggestionHelper.limitByPrefix(this.primaryKeys.stream(), input);
    }
    
    @Override
    public ConversionResult<E> convert(final String argument, final InjectedValueAccess context) {
        final E result = (E)this.map.getOrDefault((Object)argument, (Object)this.unknownValue);
        return (ConversionResult<E>)((result == null) ? FailedConversion.from(new IllegalArgumentException(this.errorMessage.apply(argument))) : SuccessfulConversion.fromSingle(result));
    }
    
    @AutoValue
    abstract static class Arguments<E>
    {
        abstract ImmutableSetMultimap<E, String> items();
        
        @Nullable
        abstract E unknownValue();
        
        abstract UnaryOperator<String> errorMessage();
        
        @AutoValue.Builder
        interface Builder<E> extends MultiKeyConverter.Builder<E>
        {
            Builder<E> items(final SetMultimap<E, String> p0);
            
            Builder<E> unknownValue(@Nullable final E p0);
            
            Builder<E> errorMessage(final UnaryOperator<String> p0);
            
            Arguments<E> autoBuild();
            
            default MultiKeyConverter<E> build() {
                return new MultiKeyConverter<E>(this.autoBuild(), null);
            }
        }
    }
    
    public interface Builder<E>
    {
        Builder<E> items(final SetMultimap<E, String> p0);
        
        Builder<E> unknownValue(@Nullable final E p0);
        
        Builder<E> errorMessage(final UnaryOperator<String> p0);
        
        MultiKeyConverter<E> build();
    }
}
