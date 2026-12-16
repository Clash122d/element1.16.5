// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.io.InputStream;

public interface KeyParser
{
    AsymmetricKeyParameter readKey(final InputStream p0) throws IOException;
}
