// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator;

import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface InputDecryptor
{
    AlgorithmIdentifier getAlgorithmIdentifier();
    
    InputStream getInputStream(final InputStream p0);
}
