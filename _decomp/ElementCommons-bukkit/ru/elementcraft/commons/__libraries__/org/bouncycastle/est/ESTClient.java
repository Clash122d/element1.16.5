// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.est;

import java.io.IOException;

public interface ESTClient
{
    ESTResponse doRequest(final ESTRequest p0) throws IOException;
}
