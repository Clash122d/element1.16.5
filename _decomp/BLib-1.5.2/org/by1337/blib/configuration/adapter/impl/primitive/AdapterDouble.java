// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterDouble implements PrimitiveAdapter<Double>
{
    @Override
    public Double deserialize(final Object src) {
        if (src instanceof final Number number) {
            return number.doubleValue();
        }
        return Double.parseDouble(String.valueOf(src));
    }
}
