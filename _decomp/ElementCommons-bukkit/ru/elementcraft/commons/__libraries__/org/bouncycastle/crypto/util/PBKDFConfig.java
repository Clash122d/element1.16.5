// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public abstract class PBKDFConfig
{
    private final ASN1ObjectIdentifier algorithm;
    
    protected PBKDFConfig(final ASN1ObjectIdentifier algorithm) {
        this.algorithm = algorithm;
    }
    
    public ASN1ObjectIdentifier getAlgorithm() {
        return this.algorithm;
    }
}
