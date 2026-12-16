// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.stream.Collector;
import java.util.function.Predicate;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import java.util.Collections;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import java.util.Set;

public class SetProperty<T> extends BaseProperty<Set<T>>
{
    private final PropertyType<T> type;
    
    @SafeVarargs
    public SetProperty(@NotNull final String path, @NotNull final PropertyType<T> type, @NotNull final T... defaultValue) {
        this(path, type, newSet(defaultValue));
    }
    
    public SetProperty(@NotNull final String path, @NotNull final PropertyType<T> type, @NotNull final Set<T> defaultValue) {
        super(path, Collections.unmodifiableSet((Set<?>)defaultValue));
        Objects.requireNonNull(type, "type");
        this.type = type;
    }
    
    @Override
    protected Set<T> getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        final List<?> list = reader.getList(this.getPath());
        if (list != null) {
            return list.stream().map(elem -> this.type.convert(elem, errorRecorder)).filter(Objects::nonNull).collect((Collector<? super Object, ?, Set<T>>)this.setCollector());
        }
        return null;
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final Set<T> value) {
        return value.stream().map((Function<? super Object, ?>)this.type::toExportValue).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
    }
    
    @NotNull
    protected Collector<T, ?, Set<T>> setCollector() {
        return (Collector<T, ?, Set<T>>)Collectors.collectingAndThen((Collector<T, ?, Set>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new), Collections::unmodifiableSet);
    }
    
    @NotNull
    private static <E> Set<E> newSet(final E[] array) {
        return Arrays.stream(array).collect((Collector<? super E, ?, Set<E>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new));
    }
}
