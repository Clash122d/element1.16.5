// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class BooleanNullSafeReplayConvertor implements Convertor<Boolean>
{
    @Override
    public Boolean convert(final Object obj) {
        if (obj == null) {
            return false;
        }
        return Long.valueOf(1L).equals(obj) || "OK".equals(obj);
    }
}
