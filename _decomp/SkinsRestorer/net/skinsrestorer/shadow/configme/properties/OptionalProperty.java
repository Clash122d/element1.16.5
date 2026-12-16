// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import java.util.function.Function;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.properties.convertresult.PropertyValue;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Optional;

public class OptionalProperty<T> implements Property<Optional<T>>
{
    private final Property<T> baseProperty;
    private final Optional<T> defaultValue;
    
    public OptionalProperty(@NotNull final Property<T> baseProperty) {
        this.baseProperty = baseProperty;
        this.defaultValue = Optional.empty();
    }
    
    public OptionalProperty(@NotNull final Property<T> baseProperty, @NotNull final T defaultValue) {
        this.baseProperty = baseProperty;
        this.defaultValue = Optional.of(defaultValue);
    }
    
    @NotNull
    @Override
    public String getPath() {
        return this.baseProperty.getPath();
    }
    
    @NotNull
    @Override
    public PropertyValue<Optional<T>> determineValue(@NotNull final PropertyReader reader) {
        final PropertyValue<T> basePropertyValue = this.baseProperty.determineValue(reader);
        final Optional<T> value = basePropertyValue.isValidInResource() ? Optional.ofNullable(basePropertyValue.getValue()) : Optional.empty();
        final boolean isWrongInResource = !basePropertyValue.isValidInResource() && reader.contains(this.baseProperty.getPath());
        return isWrongInResource ? PropertyValue.withValueRequiringRewrite(value) : PropertyValue.withValidValue(value);
    }
    
    @NotNull
    @Override
    public Optional<T> getDefaultValue() {
        return this.defaultValue;
    }
    
    @Override
    public boolean isValidValue(@Nullable final Optional<T> value) {
        return value != null && value.map((Function<? super T, ? extends Boolean>)this.baseProperty::isValidValue).orElse(true);
    }
    
    @Nullable
    @Override
    public Object toExportValue(@NotNull final Optional<T> value) {
        return value.map((Function<? super T, ?>)this.baseProperty::toExportValue).orElse(null);
    }
}
