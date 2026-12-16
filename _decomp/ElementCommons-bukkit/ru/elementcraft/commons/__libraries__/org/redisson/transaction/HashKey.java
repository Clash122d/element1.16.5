// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public final class HashKey
{
    final Codec codec;
    final String name;
    
    public HashKey(final String name, final Codec codec) {
        this.name = name;
        this.codec = codec;
    }
    
    public Codec getCodec() {
        return this.codec;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HashKey hashKey = (HashKey)o;
        return Objects.equals(this.name, hashKey.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }
}
