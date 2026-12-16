// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class ShortReplayConvertor implements Convertor<Short>
{
    @Override
    public Short convert(final Object obj) {
        if (obj == null) {
            return 0;
        }
        return Short.valueOf(obj.toString());
    }
}
