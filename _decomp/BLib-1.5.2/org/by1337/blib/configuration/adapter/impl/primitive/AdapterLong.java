// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterLong implements PrimitiveAdapter<Long>
{
    @Override
    public Long deserialize(final Object src) {
        if (src instanceof final Number number) {
            return number.longValue();
        }
        return Long.parseLong(String.valueOf(src));
    }
}
