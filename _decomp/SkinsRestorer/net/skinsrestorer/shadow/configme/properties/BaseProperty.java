// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.configme.properties.convertresult.PropertyValue;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public abstract class BaseProperty<T> implements Property<T>
{
    private final String path;
    private final T defaultValue;
    
    public BaseProperty(@NotNull final String path, @NotNull final T defaultValue) {
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(defaultValue, "defaultValue");
        this.path = path;
        this.defaultValue = defaultValue;
    }
    
    @NotNull
    @Override
    public String getPath() {
        return this.path;
    }
    
    @NotNull
    @Override
    public T getDefaultValue() {
        return this.defaultValue;
    }
    
    @NotNull
    @Override
    public PropertyValue<T> determineValue(@NotNull final PropertyReader reader) {
        final ConvertErrorRecorder errorRecorder = new ConvertErrorRecorder();
        final T value = this.getFromReader(reader, errorRecorder);
        if (this.isValidValue(value)) {
            return new PropertyValue<T>(value, errorRecorder.isFullyValid());
        }
        return PropertyValue.withValueRequiringRewrite(this.getDefaultValue());
    }
    
    @Override
    public boolean isValidValue(@Nullable final T value) {
        return value != null;
    }
    
    @Nullable
    protected abstract T getFromReader(@NotNull final PropertyReader p0, @NotNull final ConvertErrorRecorder p1);
    
    @NotNull
    @Override
    public String toString() {
        return "Property '" + this.path + "'";
    }
}
