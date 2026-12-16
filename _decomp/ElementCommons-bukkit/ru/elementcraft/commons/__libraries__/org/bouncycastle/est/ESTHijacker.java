// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.est;

import java.io.IOException;

public interface ESTHijacker
{
    ESTResponse hijack(final ESTRequest p0, final Source p1) throws IOException;
}
