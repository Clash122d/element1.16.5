// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterBoolean implements PrimitiveAdapter<Boolean>
{
    @Override
    public Boolean deserialize(final Object src) {
        if (src instanceof final Boolean b) {
            return b;
        }
        return Boolean.parseBoolean(String.valueOf(src));
    }
}
