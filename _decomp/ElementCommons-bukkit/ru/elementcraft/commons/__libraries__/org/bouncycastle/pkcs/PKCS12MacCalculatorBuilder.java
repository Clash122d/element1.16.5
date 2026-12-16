// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;

public interface PKCS12MacCalculatorBuilder
{
    MacCalculator build(final char[] p0) throws OperatorCreationException;
    
    AlgorithmIdentifier getDigestAlgorithmIdentifier();
}
