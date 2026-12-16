// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import java.util.function.Supplier;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

class BackedRoseSetting<T> extends BasicRoseSetting<T>
{
    private final RosePlugin backing;
    
    public BackedRoseSetting(final RosePlugin backing, final String key, final RoseSettingSerializer<T> serializer, final T defaultValue, final String... comments) {
        this(backing, key, (RoseSettingSerializer<Object>)serializer, () -> defaultValue, comments);
    }
    
    public BackedRoseSetting(final RosePlugin backing, final String key, final RoseSettingSerializer<T> serializer, final Supplier<T> defaultValueSupplier, final String... comments) {
        super(key, serializer, defaultValueSupplier, comments);
        this.backing = backing;
    }
    
    @Override
    public T get() {
        return this.backing.getRoseConfig().get((RoseSetting<T>)this);
    }
    
    @Override
    public boolean isBacked() {
        return true;
    }
}
