// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.inlinearray.InlineArrayConverter;

public class InlineArrayProperty<T> extends BaseProperty<T[]>
{
    private final InlineArrayConverter<T> inlineConverter;
    
    public InlineArrayProperty(@NotNull final String path, final T[] defaultValue, @NotNull final InlineArrayConverter<T> inlineConverter) {
        super(path, defaultValue);
        Objects.requireNonNull(inlineConverter, "inlineConverter");
        this.inlineConverter = inlineConverter;
    }
    
    @Override
    protected T[] getFromReader(@NotNull final PropertyReader reader, @NotNull final ConvertErrorRecorder errorRecorder) {
        final String value = reader.getString(this.getPath());
        return (T[])((value == null) ? null : this.inlineConverter.fromString(value));
    }
    
    @Override
    public Object toExportValue(final T[] value) {
        return this.inlineConverter.toExportValue(value);
    }
}
