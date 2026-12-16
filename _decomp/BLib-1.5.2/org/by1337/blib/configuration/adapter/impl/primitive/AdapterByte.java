// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterByte implements PrimitiveAdapter<Byte>
{
    @Override
    public Byte deserialize(final Object src) {
        if (src instanceof final Number number) {
            return number.byteValue();
        }
        return Byte.parseByte(String.valueOf(src));
    }
}
