// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class LongReplayConvertor implements Convertor<Long>
{
    @Override
    public Long convert(final Object obj) {
        if (obj == null) {
            return 0L;
        }
        return Long.valueOf(obj.toString());
    }
}
