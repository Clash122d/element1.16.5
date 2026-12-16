// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import java.time.Instant;

public class InstantReplyConvertor implements Convertor<Instant>
{
    @Override
    public Instant convert(final Object obj) {
        return Instant.ofEpochSecond((long)obj);
    }
}
