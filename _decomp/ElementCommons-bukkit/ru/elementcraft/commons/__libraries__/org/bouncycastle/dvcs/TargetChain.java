// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.dvcs.TargetEtcChain;

public class TargetChain
{
    private final TargetEtcChain certs;
    
    public TargetChain(final TargetEtcChain certs) {
        this.certs = certs;
    }
    
    public TargetEtcChain toASN1Structure() {
        return this.certs;
    }
}
