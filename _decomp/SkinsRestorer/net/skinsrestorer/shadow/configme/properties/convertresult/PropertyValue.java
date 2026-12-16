// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.convertresult;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public class PropertyValue<T>
{
    private final T value;
    private final boolean isValidInResource;
    
    public PropertyValue(@NotNull final T value, final boolean isValidInResource) {
        this.value = value;
        this.isValidInResource = isValidInResource;
    }
    
    @NotNull
    public static <T> PropertyValue<T> withValidValue(@NotNull final T value) {
        return new PropertyValue<T>(value, true);
    }
    
    @NotNull
    public static <T> PropertyValue<T> withValueRequiringRewrite(@NotNull final T value) {
        return new PropertyValue<T>(value, false);
    }
    
    @NotNull
    public T getValue() {
        return this.value;
    }
    
    public boolean isValidInResource() {
        return this.isValidInResource;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PropertyValue[valid=" + this.isValidInResource + ", value='" + this.value + "']";
    }
}
