// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Input;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io.Output;

public interface KryoSerializable
{
    void write(final Kryo p0, final Output p1);
    
    void read(final Kryo p0, final Input p1);
}
