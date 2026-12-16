// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import java.util.Locale;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterEnum<T extends Enum<T>> implements PrimitiveAdapter<T>
{
    private final Class<T> clazz;
    
    public AdapterEnum(final Class<T> clazz) {
        this.clazz = clazz;
    }
    
    @Override
    public Object serialize(final T obj) {
        return obj.name();
    }
    
    @Override
    public T deserialize(final Object src) {
        try {
            return Enum.valueOf(this.clazz, String.valueOf(src));
        }
        catch (final IllegalArgumentException e) {
            return Enum.valueOf(this.clazz, String.valueOf(src).toUpperCase(Locale.ENGLISH));
        }
    }
}
