// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.serializers;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Serializer;

public abstract class ImmutableSerializer<T> extends Serializer<T>
{
    public ImmutableSerializer() {
        this.setImmutable(true);
    }
}
