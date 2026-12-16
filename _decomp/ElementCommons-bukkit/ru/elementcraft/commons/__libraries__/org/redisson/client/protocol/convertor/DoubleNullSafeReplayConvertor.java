// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class DoubleNullSafeReplayConvertor extends DoubleReplayConvertor
{
    @Override
    public Double convert(final Object obj) {
        final Double r = super.convert(obj);
        if (r == null) {
            return 0.0;
        }
        return r;
    }
}
