// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RType;

public class TypeConvertor implements Convertor<RType>
{
    @Override
    public RType convert(final Object obj) {
        final String val = obj.toString();
        if ("string".equals(val)) {
            return RType.OBJECT;
        }
        if ("list".equals(val)) {
            return RType.LIST;
        }
        if ("set".equals(val)) {
            return RType.SET;
        }
        if ("zset".equals(val)) {
            return RType.ZSET;
        }
        if ("hash".equals(val)) {
            return RType.MAP;
        }
        if ("stream".equals(val)) {
            return RType.STREAM;
        }
        if ("ReJSON-RL".equals(val)) {
            return RType.JSON;
        }
        if ("none".equals(val)) {
            return null;
        }
        throw new IllegalStateException("Can't recognize redis type: " + obj);
    }
}
