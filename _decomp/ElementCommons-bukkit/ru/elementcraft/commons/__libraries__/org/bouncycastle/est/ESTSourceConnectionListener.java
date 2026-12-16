// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.est;

import java.io.IOException;

public interface ESTSourceConnectionListener<T, I>
{
    ESTRequest onConnection(final Source<T> p0, final ESTRequest p1) throws IOException;
}
