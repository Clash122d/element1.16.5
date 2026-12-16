// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface PKMACValuesCalculator
{
    void setup(final AlgorithmIdentifier p0, final AlgorithmIdentifier p1) throws CRMFException;
    
    byte[] calculateDigest(final byte[] p0) throws CRMFException;
    
    byte[] calculateMac(final byte[] p0, final byte[] p1) throws CRMFException;
}
