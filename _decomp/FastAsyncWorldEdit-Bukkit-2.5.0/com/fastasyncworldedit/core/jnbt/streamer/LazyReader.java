// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.jnbt.streamer;

import java.io.IOException;
import com.sk89q.jnbt.NBTInputStream;
import java.io.DataInputStream;

public interface LazyReader extends StreamReader<DataInputStream>
{
    void apply(final int index, final NBTInputStream stream) throws IOException;
}
