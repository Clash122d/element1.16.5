// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface AlgorithmNameFinder
{
    boolean hasAlgorithmName(final ASN1ObjectIdentifier p0);
    
    String getAlgorithmName(final ASN1ObjectIdentifier p0);
    
    String getAlgorithmName(final AlgorithmIdentifier p0);
}
