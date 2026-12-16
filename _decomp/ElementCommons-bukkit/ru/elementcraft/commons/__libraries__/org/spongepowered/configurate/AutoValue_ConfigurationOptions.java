// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializerCollection;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.MapFactory;

final class AutoValue_ConfigurationOptions extends ConfigurationOptions
{
    private final MapFactory mapFactory;
    private final String header;
    private final TypeSerializerCollection serializers;
    private final Set<Class<?>> nativeTypes;
    private final boolean shouldCopyDefaults;
    private final boolean implicitInitialization;
    
    AutoValue_ConfigurationOptions(final MapFactory mapFactory, final String header, final TypeSerializerCollection serializers, final Set<Class<?>> nativeTypes, final boolean shouldCopyDefaults, final boolean implicitInitialization) {
        if (mapFactory == null) {
            throw new NullPointerException("Null mapFactory");
        }
        this.mapFactory = mapFactory;
        this.header = header;
        if (serializers == null) {
            throw new NullPointerException("Null serializers");
        }
        this.serializers = serializers;
        this.nativeTypes = nativeTypes;
        this.shouldCopyDefaults = shouldCopyDefaults;
        this.implicitInitialization = implicitInitialization;
    }
    
    @Override
    public MapFactory mapFactory() {
        return this.mapFactory;
    }
    
    @Override
    public String header() {
        return this.header;
    }
    
    @Override
    public TypeSerializerCollection serializers() {
        return this.serializers;
    }
    
    @Override
    Set<Class<?>> nativeTypes() {
        return this.nativeTypes;
    }
    
    @Override
    public boolean shouldCopyDefaults() {
        return this.shouldCopyDefaults;
    }
    
    @Override
    public boolean implicitInitialization() {
        return this.implicitInitialization;
    }
    
    @Override
    public String toString() {
        return "ConfigurationOptions{mapFactory=" + this.mapFactory + ", header=" + this.header + ", serializers=" + this.serializers + ", nativeTypes=" + this.nativeTypes + ", shouldCopyDefaults=" + this.shouldCopyDefaults + ", implicitInitialization=" + this.implicitInitialization + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ConfigurationOptions) {
            final ConfigurationOptions that = (ConfigurationOptions)o;
            if (this.mapFactory.equals(that.mapFactory())) {
                if (this.header == null) {
                    if (that.header() != null) {
                        return false;
                    }
                }
                else if (!this.header.equals(that.header())) {
                    return false;
                }
                if (this.serializers.equals(that.serializers())) {
                    if (this.nativeTypes == null) {
                        if (that.nativeTypes() != null) {
                            return false;
                        }
                    }
                    else if (!this.nativeTypes.equals(that.nativeTypes())) {
                        return false;
                    }
                    if (this.shouldCopyDefaults == that.shouldCopyDefaults() && this.implicitInitialization == that.implicitInitialization()) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.mapFactory.hashCode();
        h$ *= 1000003;
        h$ ^= ((this.header == null) ? 0 : this.header.hashCode());
        h$ *= 1000003;
        h$ ^= this.serializers.hashCode();
        h$ *= 1000003;
        h$ ^= ((this.nativeTypes == null) ? 0 : this.nativeTypes.hashCode());
        h$ *= 1000003;
        h$ ^= (this.shouldCopyDefaults ? 1231 : 1237);
        h$ *= 1000003;
        h$ ^= (this.implicitInitialization ? 1231 : 1237);
        return h$;
    }
}
