// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterFloat implements PrimitiveAdapter<Float>
{
    @Override
    public Float deserialize(final Object src) {
        if (src instanceof final Number number) {
            return number.floatValue();
        }
        return Float.parseFloat(String.valueOf(src));
    }
}
