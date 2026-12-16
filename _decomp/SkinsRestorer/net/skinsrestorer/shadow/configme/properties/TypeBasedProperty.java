// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;

public class TypeBasedProperty<T> extends BaseProperty<T>
{
    private final PropertyType<T> type;
    
    public TypeBasedProperty(@NotNull final String path, @NotNull final T defaultValue, @NotNull final PropertyType<T> type) {
        super(path, defaultValue);
        Objects.requireNonNull(type, "type");
        this.type = type;
    }
    
    @Nullable
    @Override
    protected T getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        return this.type.convert(reader.getObject(this.getPath()), errorRecorder);
    }
    
    @Nullable
    @Override
    public Object toExportValue(final T value) {
        return this.type.toExportValue(value);
    }
}
