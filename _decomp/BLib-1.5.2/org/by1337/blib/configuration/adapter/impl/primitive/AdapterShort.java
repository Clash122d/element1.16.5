// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterShort implements PrimitiveAdapter<Short>
{
    @Override
    public Short deserialize(final Object src) {
        if (src instanceof final Number number) {
            return number.shortValue();
        }
        return Short.parseShort(String.valueOf(src));
    }
}
