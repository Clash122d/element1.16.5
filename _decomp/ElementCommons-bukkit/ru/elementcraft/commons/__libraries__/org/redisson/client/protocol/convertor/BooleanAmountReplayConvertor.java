// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class BooleanAmountReplayConvertor implements Convertor<Boolean>
{
    @Override
    public Boolean convert(final Object obj) {
        return (long)obj > 0L;
    }
}
