// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import java.util.Collections;

public class EmptyListConvertor implements Convertor<Object>
{
    @Override
    public Object convert(final Object obj) {
        if (obj == null) {
            return Collections.emptyList();
        }
        return obj;
    }
}
