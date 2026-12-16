// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.adapter.impl.primitive;

import java.util.UUID;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;

public class AdapterUUID implements PrimitiveAdapter<UUID>
{
    @Override
    public Object serialize(final UUID obj) {
        return obj.toString();
    }
    
    @Override
    public UUID deserialize(final Object src) {
        return UUID.fromString(String.valueOf(src));
    }
}
