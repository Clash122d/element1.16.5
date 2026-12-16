// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface ValueDecryptorGenerator
{
    InputDecryptor getValueDecryptor(final AlgorithmIdentifier p0, final AlgorithmIdentifier p1, final byte[] p2) throws CRMFException;
}
