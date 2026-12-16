// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.function.Function;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import java.util.Collections;
import java.util.Arrays;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import java.util.List;

public class ListProperty<T> extends BaseProperty<List<T>>
{
    private final PropertyType<T> type;
    
    @SafeVarargs
    public ListProperty(@NotNull final String path, @NotNull final PropertyType<T> type, @NotNull final T... defaultValue) {
        this(path, type, Arrays.asList(defaultValue));
    }
    
    public ListProperty(@NotNull final String path, @NotNull final PropertyType<T> type, @NotNull final List<T> defaultValue) {
        super(path, Collections.unmodifiableList((List<?>)defaultValue));
        Objects.requireNonNull(type, "type");
        this.type = type;
    }
    
    @Nullable
    @Override
    protected List<T> getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        final List<?> list = reader.getList(this.getPath());
        if (list != null) {
            return Collections.unmodifiableList((List<? extends T>)list.stream().map(elem -> this.type.convert(elem, errorRecorder)).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()));
        }
        return null;
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final List<T> value) {
        return value.stream().map((Function<? super Object, ?>)this.type::toExportValue).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
    }
}
