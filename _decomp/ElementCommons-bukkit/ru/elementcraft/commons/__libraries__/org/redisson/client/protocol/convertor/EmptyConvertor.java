// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class EmptyConvertor<R> implements Convertor<R>
{
    @Override
    public R convert(final Object obj) {
        return (R)obj;
    }
}
