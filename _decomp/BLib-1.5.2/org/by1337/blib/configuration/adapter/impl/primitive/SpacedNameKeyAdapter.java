// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import org.by1337.blib.util.SpacedNameKey;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class SpacedNameKeyAdapter implements PrimitiveAdapter<SpacedNameKey>
{
    @Override
    public Object serialize(final SpacedNameKey obj) {
        return obj.getSpace().getName() + ":" + obj.getName().getName();
    }
    
    @Override
    public SpacedNameKey deserialize(final Object src) {
        return new SpacedNameKey(String.valueOf(src));
    }
}
