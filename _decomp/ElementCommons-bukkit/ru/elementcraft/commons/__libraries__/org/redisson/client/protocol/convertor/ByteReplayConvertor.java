// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class ByteReplayConvertor implements Convertor<Byte>
{
    @Override
    public Byte convert(final Object obj) {
        if (obj == null) {
            return 0;
        }
        return Byte.valueOf(obj.toString());
    }
}
