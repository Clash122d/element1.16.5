// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.EquivalentConverter;
import java.util.Objects;
import java.util.Locale;
import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;

public class MinecraftKey
{
    private final String prefix;
    private final String key;
    private static ConstructorAccessor CONSTRUCTOR;
    
    public MinecraftKey(final String prefix, final String key) {
        this.prefix = prefix;
        this.key = key;
    }
    
    public MinecraftKey(final String key) {
        this("minecraft", key);
    }
    
    public static MinecraftKey fromHandle(final Object handle) {
        final StructureModifier<String> modifier = new StructureModifier(handle.getClass()).withTarget(handle).withType(String.class);
        return new MinecraftKey(modifier.read(0), modifier.read(1));
    }
    
    @Deprecated
    public static MinecraftKey fromEnum(final Enum<?> value) {
        return new MinecraftKey(value.name().toLowerCase(Locale.ENGLISH).replace("_", "."));
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public String getFullKey() {
        return this.prefix + ":" + this.key;
    }
    
    @Deprecated
    public String getEnumFormat() {
        return this.key.toUpperCase(Locale.ENGLISH).replace(".", "_");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MinecraftKey that = (MinecraftKey)o;
        return Objects.equals(this.prefix, that.prefix) && Objects.equals(this.key, that.key);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.prefix, this.key);
    }
    
    public static EquivalentConverter<MinecraftKey> getConverter() {
        return new EquivalentConverter<MinecraftKey>() {
            @Override
            public MinecraftKey getSpecific(final Object generic) {
                return MinecraftKey.fromHandle(generic);
            }
            
            @Override
            public Object getGeneric(final MinecraftKey specific) {
                if (MinecraftKey.CONSTRUCTOR == null) {
                    MinecraftKey.CONSTRUCTOR = Accessors.getConstructorAccessor(MinecraftReflection.getMinecraftKeyClass(), String.class, String.class);
                }
                return MinecraftKey.CONSTRUCTOR.invoke(specific.getPrefix(), specific.getKey());
            }
            
            @Override
            public Class<MinecraftKey> getSpecificType() {
                return MinecraftKey.class;
            }
        };
    }
}
