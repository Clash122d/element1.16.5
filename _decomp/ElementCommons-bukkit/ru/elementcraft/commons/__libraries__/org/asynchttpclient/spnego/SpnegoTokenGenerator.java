// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego;

import java.io.IOException;

public interface SpnegoTokenGenerator
{
    byte[] generateSpnegoDERObject(final byte[] p0) throws IOException;
}
