// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import java.util.Arrays;

public class EnumLookupRegistry<E extends Enum<E>> extends LookupRegistry<E>
{
    private final Class<E> enumType;
    
    public EnumLookupRegistry(final Class<E> enumType) {
        this.enumType = enumType;
    }
    
    public static <E extends Enum<E>> EnumLookupRegistry<E> fromEnumValues(final Class<E> enumClass) {
        final EnumLookupRegistry<E> registry = new EnumLookupRegistry<E>(enumClass);
        registry.putAll(Arrays.asList((E[])enumClass.getEnumConstants()), Enum::name);
        return registry;
    }
    
    public void putEnumIfExisting(final String key, final String enumName) {
        try {
            final E value = Enum.valueOf(this.enumType, enumName);
            this.put(key, value);
        }
        catch (final IllegalArgumentException ex) {}
    }
}
