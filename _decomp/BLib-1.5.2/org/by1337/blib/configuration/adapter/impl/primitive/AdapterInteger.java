// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterInteger implements PrimitiveAdapter<Integer>
{
    @Override
    public Integer deserialize(final Object src) {
        if (src instanceof final Number number) {
            return number.intValue();
        }
        return Integer.parseInt(String.valueOf(src));
    }
}
