// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import java.util.Objects;
import java.util.function.Supplier;

class BasicRoseSetting<T> implements RoseSetting<T>
{
    private final String key;
    private final RoseSettingSerializer<T> serializer;
    private final Supplier<T> defaultValueSupplier;
    private final String[] comments;
    
    public BasicRoseSetting(final String key, final RoseSettingSerializer<T> serializer, final T defaultValue, final String... comments) {
        this(key, (RoseSettingSerializer<Object>)serializer, () -> defaultValue, comments);
    }
    
    public BasicRoseSetting(final String key, final RoseSettingSerializer<T> serializer, final Supplier<T> defaultValueSupplier, final String... comments) {
        this.key = key;
        this.defaultValueSupplier = defaultValueSupplier;
        this.comments = ((comments != null) ? comments : new String[0]);
        this.serializer = serializer;
    }
    
    @Override
    public String getKey() {
        return this.key;
    }
    
    @Override
    public RoseSettingSerializer<T> getSerializer() {
        return this.serializer;
    }
    
    @Override
    public T getDefaultValue() {
        return this.defaultValueSupplier.get();
    }
    
    @Override
    public String[] getComments() {
        return this.comments;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BasicRoseSetting)) {
            return false;
        }
        final BasicRoseSetting<?> that = (BasicRoseSetting<?>)o;
        return Objects.equals(this.key, that.key);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.key);
    }
}
