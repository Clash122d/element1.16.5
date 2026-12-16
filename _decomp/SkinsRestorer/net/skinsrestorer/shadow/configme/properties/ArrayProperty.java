// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.function.Predicate;
import java.util.Collection;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.function.IntFunction;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;

public class ArrayProperty<T> extends BaseProperty<T[]>
{
    private final PropertyType<T> type;
    private final IntFunction<T[]> arrayProducer;
    
    public ArrayProperty(@NotNull final String path, final T[] defaultValue, @NotNull final PropertyType<T> type, @NotNull final IntFunction<T[]> arrayProducer) {
        super(path, defaultValue);
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(arrayProducer, "arrayProducer");
        this.type = type;
        this.arrayProducer = arrayProducer;
    }
    
    @Override
    protected T[] getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        final Object object = reader.getObject(this.getPath());
        if (object instanceof Collection) {
            final Collection<?> collection = (Collection<?>)object;
            return collection.stream().map(elem -> this.type.convert(elem, errorRecorder)).filter(Objects::nonNull).toArray(this.arrayProducer);
        }
        return null;
    }
    
    @NotNull
    @Override
    public Object toExportValue(final T[] value) {
        final Object[] array = new Object[value.length];
        for (int i = 0; i < array.length; ++i) {
            array[i] = this.type.toExportValue(value[i]);
        }
        return array;
    }
}
