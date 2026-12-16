// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.util.NameKey;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterNameKey implements PrimitiveAdapter<NameKey>
{
    @Override
    public Object serialize(final NameKey obj) {
        return obj.getName();
    }
    
    @Override
    public NameKey deserialize(final Object src) {
        return new NameKey(String.valueOf(src));
    }
}
